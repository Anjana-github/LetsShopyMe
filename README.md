# LetsShopyMe

A simple e-commerce shopping app — single Activity, multiple Fragments, built with **Kotlin + Jetpack Compose + MVVM + Hilt + Retrofit/OkHttp**. Data comes from the free public **FakeStoreAPI** (`https://fakestoreapi.com`) as the "global dataset."

## Features

- **Home**: auto-sliding promo banner + scrollable product grid (global product catalog)
- **Product Detail**: full product image, price, rating, description, "Add to Cart"
- **Cart**: shared cart state, quantity steppers, running total, checkout (clears cart)
- Pink + light-green brand theme throughout
- Custom pink->green animated loading spinner shown during all network calls
- Simple round shopping-bag app icon/logo
- Full unit test coverage (Repository, ViewModels, CartManager, models)

## Architecture

```
app/src/main/java/com/example/letsshopyme/
 ├─ ShopApplication.kt              <- @HiltAndroidApp entry point
 ├─ MainActivity.kt                 <- the ONLY Activity; hosts NavHostFragment
 │
 ├─ data/
 │   ├─ model/Product.kt, CartItem.kt
 │   ├─ remote/ShopApiService.kt    <- Retrofit endpoint definitions
 │   ├─ remote/ApiResult.kt         <- Loading/Success/Error wrapper
 │   └─ repository/                 <- ProductRepository (interface) + Impl
 │
 ├─ cart/CartManager.kt             <- @Singleton shared in-memory cart
 │
 ├─ di/
 │   ├─ NetworkModule.kt            <- OkHttp, Retrofit, ApiService providers
 │   └─ RepositoryModule.kt         <- binds ProductRepository -> Impl
 │
 ├─ ui/
 │   ├─ theme/                      <- Color.kt (pink/green palette), Theme.kt
 │   ├─ common/ShopLoadingAnimation.kt
 │   ├─ home/                       <- HomeFragment, HomeViewModel, HomeScreen, AutoSlidingBanner
 │   ├─ detail/                     <- ProductDetailFragment, ViewModel, Screen
 │   └─ cart/                       <- CartFragment, CartViewModel, CartScreen
 │
 └─ res/navigation/nav_graph.xml    <- Home -> Detail / Home -> Cart navigation

app/src/test/java/com/example/letsshopyme/
 ├─ viewmodel/   <- HomeViewModelTest, ProductDetailViewModelTest, CartViewModelTest,
 │                  CartManagerTest, FakeProductRepository, MainDispatcherRule
 └─ repository/  <- ProductRepositoryImplTest (MockWebServer), CartItemTest
```

### Why this is MVVM + clean architecture

- **Model** (`data/model`, `data/remote`, `data/repository`): plain data classes and a Repository interface. `ProductRepositoryImpl` is the only class that knows about Retrofit.
- **ViewModel** (`ui/*/*ViewModel.kt`): exposes UI state as `StateFlow<ApiResult<T>>`. Contains decision logic only — all actual data fetching is delegated to the Repository, all cart math to `CartManager`.
- **View** (`ui/*/*Fragment.kt` + `*Screen.kt`): Fragments are thin hosts for Compose screens. Composables read ViewModel state and forward user actions — zero business logic in the UI layer.
- **DI (Hilt)**: `NetworkModule` and `RepositoryModule` build the dependency graph once; every Fragment/ViewModel just declares what it needs and Hilt supplies it. This is also what makes the FakeProductRepository swap trivial in tests.

### Single Activity, multiple Fragments

`MainActivity` contains no UI of its own — it creates one `FragmentContainerView` and loads a `NavHostFragment` driven by `res/navigation/nav_graph.xml`, which declares the 3 destinations: `HomeFragment`, `ProductDetailFragment`, `CartFragment`.

### Auto-sliding banner

`AutoSlidingBanner.kt` uses Compose's `HorizontalPager` plus a `LaunchedEffect` loop that calls `animateScrollToPage` every 3 seconds, wrapping back to the first banner after the last.

## Running the unit tests

```bash
./gradlew test
```

or right-click `app/src/test` in Android Studio -> **Run Tests**. Tests cover:
- JSON parsing + correct endpoint paths (via MockWebServer)
- ViewModel state transitions (Loading -> Success / Error, retry)
- Cart math (add/remove/increase/decrease/total/clear)

## How to open in Android Studio

1. Unzip and open the project **root folder**.
2. Let Gradle sync (downloads dependencies — internet required on first run).
3. Run on an emulator/device (minSdk 23+).

> Note: the Gradle wrapper `.jar` binary isn't included in this zip. Android Studio will offer to regenerate it on first open — accept that prompt.

## Pushing to GitHub

```bash
cd LetsShopyMe
git init
git add .
git commit -m "Initial commit: LetsShopyMe (Compose + MVVM + Hilt + Retrofit)"
git branch -M main
git remote add origin <your-repo-url>
git push -u origin main
```
