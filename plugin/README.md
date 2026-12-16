# Animind Studio Agent Plugin

Let AI agents (Codex, Claude Code, Cursor, Antigravity, WorkBuddy, OpenClaw) generate images and videos directly with your Animind Studio account via Remote Streamable HTTP MCP + OAuth 2.1.

## Quick Setup

> Replace `https://your-animind-domain.example/mcp` in `.mcp.json` (or your client's MCP config) with your deployed Animind Studio origin before publishing this directory as a Git repository.

### Codex
```bash
codex plugin marketplace add <your-git-repo-url> --ref main
codex plugin add animind@animind
```

### Claude Code
```text
/plugin marketplace add <your-git-repo-url>
/plugin install animind@animind
```

### WorkBuddy
In WorkBuddy, choose either option:
1. **UI Custom Connector**: Open **连接器 (Connectors) → 自定义连接器 (Custom Connector)** and enter your remote MCP URL `https://your-animind-domain.example/mcp`.
2. **Config file (`~/.workbuddy/mcp.json`)**:
```json
{
  "mcpServers": {
    "animind": {
      "type": "http",
      "url": "https://your-animind-domain.example/mcp"
    }
  }
}
```
Approve the plugin prompt on first invocation and complete OAuth 2.1 consent in your browser.

### Cursor / Antigravity / Generic MCP Clients
Add the remote HTTP MCP server in your client settings:
```json
{
  "mcpServers": {
    "animind": {
      "type": "http",
      "url": "https://your-animind-domain.example/mcp"
    }
  }
}
```

## Authentication
On first tool call, your client will automatically discover `/.well-known/oauth-protected-resource`, register a PKCE OAuth client, and open your browser to authorize access with your Animind Studio account.

## Included Tools
- `list_models` — List enabled image & video models, pricing, and constraints
- `get_account_status` — Inspect user profile & credit balance
- `generate_image` — Async text-to-image / image-to-image
- `generate_video` — Async text-to-video / image-to-video / first-last-frame-to-video
- `get_task_status` — Query task status & output URLs (supports up to 15s wait)
- `list_tasks` — View recent generation tasks
- `list_references` — Browse reference gallery assets
