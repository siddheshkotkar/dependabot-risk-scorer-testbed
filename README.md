# dependabot-risk-scorer-testbed

Test repo for [Dependabot Risk Scorer](https://github.com/siddheshkotkar/dependabot-risk-scorer).

A small Spring Boot app whose dependencies are **deliberately pinned to old versions** so that Dependabot keeps opening PRs against it. The code intentionally calls APIs that newer versions deprecated or changed, so the risk scorer has real usages to find.

⚠️ Not meant to be deployed. Do not "fix" the versions by hand — merging or closing the Dependabot PRs is part of testing.

| Library | Pinned version | What the code uses on purpose | Expected signal |
|---|---|---|---|
| Spring Boot (BOM) | 3.0.13 | Web starter | Major upgrade → **high risk** |
| Jackson (BOM) | 2.14.0 | `ObjectMapper.configure(MapperFeature, …)` (deprecated) | Deprecation, BOM-managed version |
| Guava | 31.1-jre | `Files.createTempDir()` (deprecated, security advisory) | **Urgency + risk** |
| Commons Lang3 | 3.12.0 | `StringUtils.equals` / `containsIgnoreCase` (deprecated in 3.18) | Deprecation |
| Commons Text | 1.9 | `StringSubstitutor(Map)` only (safe usage) | **Urgent (CVE-2022-42889) but low risk** |

## Build

```bash
./mvnw verify
```

## License

[Apache License 2.0](LICENSE)
