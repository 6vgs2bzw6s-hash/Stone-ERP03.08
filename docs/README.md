# Documentation

This directory contains documentation that explains how StoneERP is designed, developed, operated, and integrated.

## Intended structure

- `getting-started/` — local setup and contributor onboarding.
- `development/` — engineering practices, build conventions, and testing guidance.
- `operations/` — deployment, observability, incident response, and runbooks.
- `integrations/` — consumer-facing integration and API guidance.
- `decisions/` — documentation supporting architecture decisions; the authoritative ADRs remain in [`architecture/`](../architecture/).

The [Platform SDK architecture](platform-sdk-architecture.md) documents the responsibilities and allowed dependency graph for reusable platform modules.

Create a focused Markdown document in the appropriate area as work begins. Keep implementation details close to the relevant module and link to them from here when they are useful across the monorepo.
