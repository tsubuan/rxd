# AGENTS.md

このリポジトリ向けのエージェント向けガイダンス。各記述はコードで検証できるものとする。

## ビルドと実行
- Java 25 toolchain (build.gradle); Gradle wrapper 9.5.0; Spring Boot 4.2.1 Gradle plugin。
- `./gradlew build` — compile + bootJar (`jar` はスキップ: `jar.enabled=false` のため)。
- `./gradlew bootRun` — devtools 付きで実行。
- `./gradlew bootBuildImage` — OCI イメージをビルド。
- `./gradlew test` — テスト実行。

## レイアウト
- 単一 Gradle プロジェクト (settings.gradle に include なし)。メインクラスは `com.tsubuan.rxd.RxdApplication`。
- パッケージ `com.tsubuan.rxd`: controller, service, repository (Spring Data JPA), model, form, converter, exception, radiko (radiko.jp API の DTO), feed (RSS/iTunes), meta, task (cron), config。
- レイヤー: controller -> service -> repository。`ProgramSpecification` が findAll のフィルタ (from/to/station/keyword/scheduledOnly) を組み立てる。

## API 構成
- `/api/{region,area,station,unit,artist,template,channel,program,profile/{id}}` 配下の CRUD に加え、ApiController の特殊エンドポイント: `/api/jobs`, `/api/scan[/{channel}]`, `/api/schedule/{stationCode}/{yyyyMMddHHmm}`, `/api/fetch/{yyyyMMdd}`, `/api/fetched`, `/api/birthday.ics`。RSS フィードは `GET /feed` (XML。channel は任意)。
- Spring Data REST が有効: 9 つの repository インターフェースがルートに HAL で公開される (`/stations`, `/areas`, `/units`, `/templates`, `/artists`, `/profiles`, `/regions`, `/programs`, `/channels`)。振る舞いを決めるなら明示的な `/api/*` コントローラを優先。

## 設定
- 既定のデータソースは SQLite (`/home/radio/db/rxd.db`)。env `DATASOURCE_URL` で上書き可。`driver-class-name` は application.yml で `org.sqlite.JDBC` に固定されているため、MySQL を指す DATASOURCE_URL を設定すると失敗する ("Driver org.sqlite.JDBC claims to not accept jdbcUrl...")。compose.yaml の MySQL (mysql:8.4.5) は使用不可 (MySQL JDBC driver が classpath にないため)。
- SQL 初期化は既定で off (env `SQL_INIT_MODE`)。常時実行するなら `SQL_INIT_MODE=always` で src/main/resources/schema.sql と data.sql を実行。
- 環境変数の上書き: DATASOURCE_URL/USER/PASS, SERVER_PORT, CONTENT_DIR, IMAGE_DIR, SQL_INIT_MODE, JPA_SHOW_SQL。
- プロファイル: `application-dev.yml` は JPA show-sql を on、`application-prod.yml` は off。本番は work/deploy/rxd.service (`--spring.profiles.active=prod`)。
- `rxd.*`: api-url (既定 https://radiko.jp/v3), contents-dir, contents-prefix, image-dir, image-prefix, realtime-only (JOAK, JOAK-FM), minDuration (600)。

## ドメインルール
- 番組取得は RestClient (gzip on, 5秒の read timeout) 経由で radiko.jp の XML/JSON エンドポイントを呼ぶ。checked な area のみ対象とし、duration >= minDuration (parse できない場合は通過) かつ featured-artist パターン (checked な artists/units) に一致するものだけ残す。
- 番組が「downloaded」なのは contentLength > 0 のとき。メディアファイルは contentsDir/<channel> 配下で `yyyyMMddHHmm-<code>.m4a` という名前。`/api/scan[/{channel}]` がこれらのファイルから contentLength を設定する。
- JPA converter: LocalDate "yyyy-MM-dd", LocalTime "HH:mm:ss", LocalDateTime "yyyy-MM-dd HH:mm:ss", DayOfWeek は ordinal, List<String> はカンマ区切りで格納。
- `spring-boot-starter-cache` は入っており StationService に @Cacheable があるが @EnableCaching がないため、キャッシュは効かない。
- タイムゾーンは未設定。コードは JST を前提としている (radioDate は dateTime から 5 時間引いた日付。feed の pubDate は Asia/Tokyo で整形)。

## インストラクショーソース
- AGENTS.md/CLAUDE.md/.cursor/copilot instructions とリポジトリローカルの opencode.json は存在しない。
