# Два задания курса «Разработка Android-приложений на Kotlin»

Курс: https://stepik.org/course/4792 (177/177), [сертификат](https://stepik.org/certificate/53d006d01cd4dfa774cd4c9952687092b75bacbf.pdf).

**Темы MAD:** основы Kotlin, разметка и View, обработка событий, Activity и Intent, ListView, GridView, Spinner, разрешения, файлы, уведомления, тесты Espresso, публикация.

## Запуск

1. Открыть папку в Android Studio, дождаться синхронизации Gradle.
2. Выбрать `calculator` или `squareslist` и нажать Run ▶.
3. Тесты: `gradlew test`.

## 1. Целочисленный калькулятор (`calculator`)

**Задача.** Сложение, вычитание, умножение и деление целых чисел. При неверном вводе выводится `Input Error`, при делении на ноль — `Div by zero`.

**Устройство.** Вычисления вынесены в `Calculator`, `MainActivity` обрабатывает кнопки и выводит ответ. Используется `BigInteger`, поэтому переполнения нет.

**Проверка.** 14 тестов: сценарии проверочных тестов курса, сверка с обычной арифметикой, большие числа и ошибки ввода.

<img src="screenshots/calculator-result.png" width="200"> <img src="screenshots/calculator-div-by-zero.png" width="200">

## 2. Список с динамической длиной (`squareslist`)

**Задача.** Список показывает квадраты чисел от 1 до значения ползунка (0–20).

**Устройство.** При движении `SeekBar` функция `squaresUpTo` строит новый список, `ArrayAdapter` обновляет `ListView`.

**Проверка.** 10 тестов: сценарии проверочных тестов курса (0, 1, 10, 20 и выход за границу) и поворот экрана.

<img src="screenshots/squareslist-5.png" width="200"> <img src="screenshots/squareslist-10.png" width="200">

## Результат

12.12.2026, `gradlew clean assembleDebug test`: сборка успешна, пройдено 24 теста из 24. Интерфейс проверен и скриншоты сняты в Robolectric, на устройстве приложения не запускались.
