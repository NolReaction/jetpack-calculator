# Jetpack Calculator

Здесь я пробовал Jetpack Compose на интерфейсе калькулятора. Собрал экран с кнопками и полем ввода, использовал Material 3 и `rememberSaveable` для состояния.

В репозитории сохранились только два файла:

- [MainActivity.kt](app/src/main/java/com/sharky/learncompose/MainActivity.kt): экран, кнопки и обработка нажатий.
- [Color.kt](app/src/main/java/com/sharky/learncompose/ui/theme/Color.kt): цвета интерфейса.

Вычисления я пока не добавил. Кнопки дописывают свои подписи в строку, а отдельной логики для `=`, `AC` и удаления ещё нет.

Это учебный фрагмент, а не готовый Android-проект: здесь нет Gradle, manifest и остальных файлов сборки. Чтобы посмотреть экран, можно создать в Android Studio проект с Compose и Material 3 и перенести в него эти исходники, согласовав package и Activity. Отдельно этот репозиторий не собирается.

Я оставил его как часть своей практики Compose.
