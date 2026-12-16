package com.animindstudio.service;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;

import com.animindstudio.agent.AgentTaskOrchestrator;
import com.animindstudio.ai.AiProviderAdapterRegistry;
import com.animindstudio.ai.provider.CustomProviderAdapter;
import com.animindstudio.common.BusinessException;
import com.animindstudio.common.ErrorCode;
import com.animindstudio.config.AnimindProperties;
import com.animindstudio.repository.AiTaskRepository;
import com.animindstudio.security.CurrentUserProvider;
import com.animindstudio.task.AiTaskEventPublisher;
import com.animindstudio.task.AiTaskQueue;
import com.animindstudio.task.ModelTaskExecutionDispatcher;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.transaction.reactive.TransactionalOperator;

/**
 * AI模型目录访问权限测试。
 *
 * @author   zhenglin.cn.cq@gmail.com
 * @date     2026-07-24 23:09
 */
class AiTaskModelAccessTest {

    /**
     * 未登录用户查询模型目录时应被拒绝，并且不得读取平台模型配置。
     *
     * @return void 无返回值
     */
    @Test
    void shouldRejectModelCatalogRequestWithoutAuthenticatedUser() {
        PersistenceService persistenceService = mock(PersistenceService.class);
        org.mockito.Mockito.when(persistenceService.requireStorageWritable(org.mockito.ArgumentMatchers.anyLong())).thenReturn(reactor.core.publisher.Mono.empty());
        AiTaskService service = new AiTaskService(com.animindstudio.TeamTestSupport.taskScope(), mock(AiTaskRepository.class), new CurrentUserProvider(), mock(AnimindProperties.class), persistenceService, null, com.animindstudio.MediaAccessTestSupport.echo(), mock(AiTaskEventPublisher.class), mock(AiTaskQueue.class), mock(ModelTaskExecutionDispatcher.class), mock(AgentTaskOrchestrator.class), mock(AiProviderAdapterRegistry.class), mock(CustomProviderAdapter.class), mock(CreditService.class), mock(TransactionalOperator.class));

        BusinessException exception = Assertions.assertThrows(BusinessException.class,
                () -> service.listModels().block());

        Assertions.assertEquals(ErrorCode.TOKEN_INVALID, exception.getCode());
        verifyNoInteractions(persistenceService);
    }
}
