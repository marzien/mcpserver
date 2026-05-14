# Nexxar MCP Server

A [Model Context Protocol (MCP)](https://modelcontextprotocol.io) server built with Spring Boot and Spring AI that exposes financial data and sustainability reporting tools to AI assistants such as Claude Desktop.

## What it does

The server provides 8 tools across three domains:

### Market data — `FinnhubTools`
Calls the live [Finnhub](https://finnhub.io) REST API.

| Tool | Description |
|---|---|
| `getStockQuote` | Current price, change, %, high, low, open for a ticker (e.g. `OMV.VI`) |
| `getCompanyMetrics` | P/E ratio, EPS, 52-week high/low, market cap |

### ESG & sustainability — `EsgMcpTools`
Combines live Finnhub ESG data with internal mock sustainability KPIs.

| Tool | Description |
|---|---|
| `getEsgScores` | Environmental, Social, Governance scores (0–100) plus risk level and performance rating |
| `getInternalEsgKpis` | Internal KPIs: CO₂ Scope 1/2/3, energy, water, waste, gender ratio — with ESRS and GRI references |
| `checkSectionCompliance` | Checks a report section against ESRS, GRI, TCFD, or IIRC and returns missing disclosures |

### Report editing — `NxrEditMcpTools`
Manages digital annual report structure and KPI values (mock data).

| Tool | Description |
|---|---|
| `listReportChapters` | Lists all chapters of a report with status: DRAFT / IN_REVIEW / APPROVED / PUBLISHED |
| `getChapterContent` | Returns the full HTML body of a chapter |
| `updateKpiValue` | Updates a KPI value (revenue, headcount, CO₂ etc.) with an audit note |

## Requirements

- Java 26
- Maven (wrapper included: `./mvnw`)
- A [Finnhub API key](https://finnhub.io) (free tier works)

## Build

```bash
./mvnw clean package -DskipTests
```

The fat JAR is written to `target/McpServer-0.0.1-SNAPSHOT.jar`.

## Run

```bash
java -jar target/McpServer-0.0.1-SNAPSHOT.jar
```

The server communicates over **stdio** (stdin/stdout). It is not an HTTP server — it is meant to be launched as a subprocess by an MCP client such as Claude Desktop.

## Configuration

| Property | Env var | Default | Description |
|---|---|---|---|
| `finnhub.api.key` | `FINNHUB_API_KEY` | — | Finnhub API key (required) |
| `finnhub.api.base-url` | — | `https://finnhub.io/api/v1` | Finnhub base URL |
| `mcp.server.api-key` | — | `secret` | API key checked on `/mcp/**` routes when running in HTTP mode |

Set `finnhub.api.key` either in `application.properties` or as the environment variable `FINNHUB_API_KEY`.

## Claude Desktop integration

Add the following to `~/Library/Application Support/Claude/claude_desktop_config.json` (macOS):

```json
{
  "mcpServers": {
    "nexxar-local": {
      "command": "java",
      "args": [
        "-jar",
        "/absolute/path/to/target/McpServer-0.0.1-SNAPSHOT.jar"
      ],
      "env": {
        "FINNHUB_API_KEY": "your-finnhub-api-key"
      }
    }
  }
}
```

Restart Claude Desktop after editing the config. The server name `nexxar-local` will appear in the tools panel.

## Claude Desktop — Example Prompts

Use these to trigger each tool in Claude Desktop after connecting.

### Financial data (`FinnhubTools`)

```
[x] What is the current stock price of OMV (OMVKY)?
[] Show me the stock quote for AAPL including today's change and percentage.
[] What are the key financial metrics for BMW — P/E ratio, EPS and 52-week range?
[] Get the market cap and EPS for STMicroelectronics (ticker: STM).
[] Compare the current stock price of OMV.VI and EVN.VI.
```
### ESG scores (`EsgMcpTools`)

```
[] What is the ESG score for OMV? Is their environmental risk low or high?
[] Fetch ESG scores for BMW.DE and tell me if they outperform their sector.
[] Get the internal sustainability KPIs for client omv-at for the year 2024.
[] What CO2 and energy KPIs does nexxar track for hhla-de in 2023?
[] Check this text for ESRS E1 compliance:
"Our company reduced Scope 1 emissions by 12% in 2024 through renewable energy initiatives."
Standard: ESRS, Topic: ESRS E1
[] Is this section GRI 305 compliant?
"We report total GHG emissions of 450,000 tonnes CO2e for fiscal year 2024."
```
### CMS management (`NxrEditMcpTools`)

```
[] List all chapters of the report omv-annual-2024 and their status.
[] Which chapters in hhla-sustainability-2024 are still in DRAFT?
[] Show me the content of chapter omv-annual-2024-ch-01.
[] Proofread the chapter with ID omv-annual-2024-ch-03 and suggest improvements.
[] Update the KPI revenue_eur_m to 15234.5, source: "Audited Q4 2024 financials".
[] Set the headcount KPI to 25800, source: "HR system export 2024-12-31".
```
### Combined / multi-tool prompts

```
[] Get the current OMV stock price and their ESG scores, then summarise both for an investor relations section of an annual report.
[] Fetch BMW's financial metrics and ESG score. Based on that data,draft a short 3-sentence investor highlights paragraph.
[] List the chapters of omv-annual-2024, then show me the content of any chapter that is still in DRAFT status.
```

## Mock data

`EsgMcpTools` and `NxrEditMcpTools` use in-memory mock repositories:

- **`SustainabilityMetricRepository`** — 7 hardcoded KPIs (CO₂ Scope 1/2/3, energy, water, waste, gender diversity) returned for any `clientId` / `year`
- **`ReportChapterRepository`** — 5 chapters (Executive Summary, Strategy, Sustainability, Governance, Financial Performance) with mixed statuses
- **`KpiValueRepository`** — 5 KPIs (revenue, headcount, CO₂ emissions, energy, EBIT) stored in a `ConcurrentHashMap`; `updateKpiValue` mutations persist for the lifetime of the process

Replace these with real JPA repositories backed by your database to connect to production data.

## Project structure

```
src/main/java/com/example/mcpserver/
├── NexxarMcpServerApplication.java   # Entry point
├── McpSecurityConfig.java            # API-key auth (active in HTTP/servlet mode only)
├── config/
│   └── McpConfig.java               # RestClient.Builder bean + explicit tool registration
├── service/
│   ├── FinnhubTools.java            # Market data tools
│   ├── EsgMcpTools.java             # ESG & compliance tools
│   └── NxrEditMcpTools.java         # Report chapter & KPI tools
├── repository/                       # Mock in-memory repositories
└── model/                            # Records and POJOs (DTOs)
```

## Running tests

```bash
./mvnw test
```

## Context
This project was built as a pitch demo for a Java developer position at nexxar GmbH — Vienna's leading agency for digital annual and sustainability reports. The MCP server demonstrates how AI assistants could be given structured, real-time access to financial data, ESG metrics, and report CMS content — enabling AI-assisted authoring of annual reports for clients like OMV, HHLA, and STMicroelectronics.
