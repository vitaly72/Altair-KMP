# CLAUDE.md

Guidance for working in Altair.

## Project

Altair is a Kotlin Multiplatform app with a Compose Multiplatform UI. It has two Gradle modules:

- `:androidApp` is the Android application, including `MainActivity`, `AltairApplication`, and the Android Metro graph.
- `:shared` contains shared UI, features, domain models, data, and platform source sets: `commonMain`, `androidMain`, and `iosMain`.

The Android app targets API 37, supports API 30 and above, and uses Java 11 bytecode.

## Commands

```bash
# Build every target and run its configured tests
./gradlew build

# Assemble the Android debug app
./gradlew :androidApp:assembleDebug

# Run all shared-module tests
./gradlew :shared:allTests

# Run Android host-side tests in the shared module
./gradlew :shared:testAndroidHostTest

# Run standard verification tasks
./gradlew :shared:check
```

Use the Gradle wrapper. There are no project-specific setup steps, credential files, schema downloads, translation downloads, or code-generation commands to run before building.

## Architecture

Keep platform-independent code in `shared/src/commonMain`. Put Android-only code in `shared/src/androidMain` or `androidApp`, and iOS-only code in `shared/src/iosMain`.

The shared code is organized by responsibility:

- `feature/*/presentation` contains Compose screens, UI state, navigation keys, and ViewModels.
- `domain/model` contains models consumed by the UI and repositories.
- `data/repository` exposes repository interfaces and their implementations.
- `data/datasource` and `data/remote/api` contain caching and Ktor-backed network access.
- `core/designsystem` owns app colors, typography, theming, and shared UI pieces.
- `di` and `data/di` configure Metro bindings.

Keep feature UI dependent on repository interfaces and domain models. Network DTOs and HTTP details stay in the data layer. The current local NASA cache is in memory; no database layer is configured.

## UI And Navigation

Use Compose Multiplatform and Material 3. Reuse the existing design-system theme and components before adding new styling primitives.

Navigation uses Jetpack Navigation 3. A destination is a `@Serializable` `NavKey`; `AltairApp.kt` owns the `rememberNavBackStack`, the `NavDisplay`, and the entry providers. Add a new destination by:

1. Creating a serializable navigation key in the feature package.
2. Registering that key in `navigationConfig` in `AltairApp.kt` so back-stack state can be restored.
3. Adding an `entry` to the `NavDisplay` provider and navigating by adding/removing keys from the back stack.

Do not introduce `NavController`, route strings, or a second navigation host.

Shared strings and drawable/font resources belong in `shared/src/commonMain/composeResources`. Android-only resources belong in `androidApp/src/main/res`.

## Dependency Injection

Metro is the dependency-injection framework. `AltairApplication` creates `AndroidRootGraph`, and Compose receives its ViewModel factory through `AltairApp`.

- Use `@Inject`, `@ContributesBinding(AppScope::class)`, and `@SingleIn(AppScope::class)` for app-scoped implementations of interfaces.
- Use a `@BindingContainer` with `@Provides` for framework or configured objects, such as `HttpClient`. Add the container to `AndroidRootGraph` when it must be part of the app graph.
- Register ViewModels with `@Inject`, `@ViewModelKey`, and `@ContributesIntoMap(AppScope::class, binding = binding<ViewModel>())`. Screens obtain them with `metroViewModel()`.

Do not add Koin or Hilt patterns to this project.

## Data And Networking

HTTP uses Ktor with Kotlinx Serialization. `DataProviders` configures the shared `HttpClient`; Android and iOS supply the engine dependencies in their respective source sets. Coil loads images in Compose. The app currently calls NASA and Spaceflight News REST APIs.

### Patterns

- Repository pattern with interfaces, bound via `@ContributesBinding(AppScope::class)`.
- Use cases for business logic, injected directly as typed dependencies.
- Room database for local persistence.

### Naming Conventions

- **Composable functions:** PascalCase (e.g., `FeatureScreen()`)
- **Regular functions:** camelCase
- **ViewModels:** `{Feature}ViewModel`
- **Presenters:** `{Feature}Presenter`
- **Destinations / nav keys:** `{Feature}Key` (e.g. `InsurancesKey`, `ChatKey`)
- **Entry functions:** `{feature}Entries`
- **Use cases:** `{Action}{Domain}UseCase` (e.g., `GetHomeDataUseCase`)

### Imports

**Import the type, never the namespace.** An import may shorten a qualified reference only when the
short name still says what it is to someone reading that line cold, without scrolling to the import
list. Sealed subclasses, enum entries and other types pass that test. A member reached through a
receiver that carries the meaning does not.

Always allowed (this is the house style, ~1200 such imports exist):

```kotlin
import com.hedvig.android.feature.home.home.ui.HomeUiState.Success   // `is Success ->` reads fine
import com.hedvig.android.design.system.hedvig.TooltipDefaults.BeakDirection.TopEnd
import kotlin.time.Duration.Companion.seconds                        // enables the `5.seconds` idiom
```

Never allowed, because the receiver is the meaning:

```kotlin
import hedvig.resources.Res.string      // ❌ `stringResource(string.FOO)`  → use `Res.string.FOO`
import hedvig.resources.Res.drawable    // ❌ `painterResource(drawable.x)` → use `Res.drawable.x`
import kotlin.time.Clock.System         // ❌ `System.now()`               → use `Clock.System.now()`
```

`Res` and `Clock` are the two that come up most: 193 files import `hedvig.resources.Res` plainly and
that is the standard. `System.now()` additionally reads as `java.lang.System` to anyone skimming.

**Separately: never make an import-only change to a line you are not otherwise editing.** Converting
existing `HomeEvent.RefreshData` call sites to a bare `RefreshData` (or the reverse) is a whole-file
rewrite disguised as a diff. It buries the real change under churn and makes review and `git blame`
worse for no behavioural gain.

**Why:** both halves of this rule protect the reader. The first protects whoever reads the line
later, the second protects whoever reviews the PR now. PR #3100 was one screen refactor carrying 29
gratuitous new imports and ~60 rewritten call sites, and the formatting noise overshadowed the
actual work.

**How to apply:** if you are touching a line for a real reason, use the correct form. If you are not
touching it, leave its qualification exactly as it is. Import cleanups that are genuinely wanted go
in their own commit.

### Comments

Code comments and KDoc must describe the **current** code and stand on their own. A comment fails to earn its place in two ways: it tells the wrong kind of story, or it repeats what is already there. Before writing one, apply the test: *would this make sense to someone reading the file cold, with no knowledge of the PR, the conversation, or what was decided against?* If not, it does not belong in the source. Do not reference:

- **History / migration:** "Replaces Nav2…", "used to live in…".
- **Rejected alternatives:** "…not the iOS glass", "instead of the old Y".
- **Conversation / design-process state:** "pending design", "for now", "TBD".

When tempted to write "X instead of Y", drop the Y half and justify X on its own terms. If that leaves nothing, the code was self-explanatory, so delete the comment. Migration/history/process context belongs in the commit message.

**Say only what the code and its neighbours don't.** A comment must add information not already visible at its location. Do not restate a signature, a type, or a contract that a nearby or interface KDoc already documents; a paraphrase of something visible at the same spot is noise. Keep it to the non-obvious point (usually the *why*); if it grows into several lines re-describing mechanics that the code already shows, cut it back. If the same point already lives elsewhere (an interface's KDoc, a constant's own comment), state it once, at the spot that owns it, rather than repeating it at each use. Prefer no comment over a redundant or verbose one.