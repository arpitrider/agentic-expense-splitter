# Agentic Expense Splitter

AI agent that scans receipts (photo/text), splits bills across participants, and predicts budgets. Designed as a deployable SaaS with a clean Java/Quarkus backend and room for a lightweight frontend later.

## Features
- Receipt ingestion: image or text
- Line-item extraction and normalization
- Smart split rules: equal, proportional, or custom
- Budget prediction per person and category
- Audit trail for every split

## Architecture
- Backend: Java + Quarkus
- AI layer: LangChain4j + Claude (API)
- Storage: S3 for receipts, Postgres for metadata
- Runtime: AWS Lambda for async ingestion, API for sync split

## API (MVP)
- `POST /api/receipts/split`
  - Input: participants + items + total
  - Output: per-participant allocations + notes

## Quickstart
1. Configure env vars:
   - `ANTHROPIC_API_KEY`
   - `S3_BUCKET`
   - `DATABASE_URL`
2. Run locally:
   - `mvn quarkus:dev`

## Configuration
- `quarkus.http.port`: API port (default 8080)

## Deployment
- Containerize with `Dockerfile`
- Deploy to AWS (Lambda for ingestion, ECS/Fargate for API)

## Roadmap
- OCR pipeline for receipts
- Async ingestion with S3 + Lambda
- Budget forecasting with historical trends
- Web UI for upload and split review

## Metrics
- `daily_active_users`
- `receipts_processed`
- `splits_completed`

## Contributing
Issues and PRs welcome. Please include tests and keep changes focused.

## License
MIT
