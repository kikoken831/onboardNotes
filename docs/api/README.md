# DSA Practice API

Static JSON endpoint for agents (Muse, MCP, etc.) to query practice status.

## Endpoint

```
GET /api/status.json
```

Hosted on GitHub Pages. Updated every time `./judge pages` is run and pushed.

## Response shape

```jsonc
{
  "generated": 1733100000.0,         // epoch seconds
  "generated_iso": "2026-12-01T23:00:00",
  "total_solved": 115,
  "total_implemented": 306,

  "due": [                            // re-solves due today, most overdue first
    {
      "slug": "two-sum",
      "difficulty": "Easy",
      "tier": 2,
      "patterns": ["hash-table"],
      "overdue_days": 2,
      "statement": "## Two Sum\n\nGiven an array..."   // full problem text, hints stripped
    }
  ],

  "next_new": [                       // next 3 unsolved problems in catalogue order
    {
      "slug": "container-with-most-water",
      "difficulty": "Medium",
      "tier": 3,
      "patterns": ["two-pointers"],
      "statement": "## Container With Most Water\n..."
    }
  ]
}
```

## Usage for an MCP / AI agent

Fetch the endpoint URL and parse the JSON. Example prompt context:

```
You have access to my DSA practice status at:
  https://<username>.github.io/onboardNotes/api/status.json

Before each session:
1. Fetch the endpoint
2. If `due` is non-empty, quiz me on those problems first (they are overdue re-solves)
3. Otherwise, pick from `next_new`
4. Use the `statement` field to present the problem — do not look it up elsewhere
5. After I solve it, I will run `judge run <slug>` on my machine to verify
```

## Building a local MCP server (future)

For a live, interactive version that doesn't require push-to-deploy:

```
dsaPractice/
└── tools/
    └── mcp_server.py      # to be created
```

The MCP server would expose these tools:

| Tool | Description | Returns |
|---|---|---|
| `get_due` | Problems due for re-solve today | Same as `due` array above |
| `get_next_new(n)` | Next `n` unsolved problems | Same as `next_new` array above |
| `get_status` | Overall progress summary | solved/total counts, streak, hours |
| `mark_solved(slug)` | Record a solve (calls `progress.record`) | Updated schedule |

Implementation sketch:

```python
# tools/mcp_server.py
from tools.judge import catalogue, progress, pages

# Use any MCP SDK (e.g. @modelcontextprotocol/sdk for Python)
# Register tools that call the existing progress/catalogue modules:
#
#   get_due()       → progress.due_now() + catalogue.by_slug() for each
#   get_next_new(n) → same logic as pages.build_api() next_new section
#   get_status()    → progress.summary() + progress.total_practice_seconds()
#   mark_solved()   → progress.record(slug, "ACCEPTED")
#
# The modules read/write .progress.json directly, so the server
# always reflects the latest state without needing a rebuild.
```

To wire it into Claude Code, add to `.claude/settings.json`:

```json
{
  "mcpServers": {
    "dsa-practice": {
      "command": "python3",
      "args": ["tools/mcp_server.py"],
      "cwd": "/path/to/dsaPractice"
    }
  }
}
```
