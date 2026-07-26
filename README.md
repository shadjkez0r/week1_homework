# 🛡️ Java Immutability & Defensive Copying Lab

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.8%2B-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Testing](https://img.shields.io/badge/Tests-JUnit%205%20%7C%20AssertJ-4EAA25?style=for-the-badge)
![Theme](https://img.shields.io/badge/Theme-Pok%C3%A9mon%20Domain-purple?style=for-the-badge)

Учебный и исследовательский проект (Week 1 Homework), посвященный фундаментальным концепциям проектирования неизменяемых классов (Immutable Objects) в Java, защите от внешних мутаций через защитное копирование (Defensive Copying), а также написанию выразительных Unit-тестов с использованием **JUnit 5** и библиотеки утверждений **AssertJ**.

---

## 🎯 Цели и задачи проекта

Главная задача лабораторной работы — создать абсолютно неизменяемый доменный класс `ImmutablePokemonMaster`, который невозможно "взломать" или модифицировать после создания ни через конструктор, ни через геттеры, даже если внутреннее состояние содержит ссылки на изменяемые объекты (`Pokemon`).

---

## 🏗️ Структура проекта и ключевые техники

```text
src/main/java/org/megatron/
├── Pokemon.java                 # Мутабельный доменный класс (содержит сеттеры, геттеры и конструктор копирования)
└── ImmutablePokemonMaster.java  # Строго неизменяемый класс-контейнер (Master -> Pokemon)

src/test/java/org/megatron/
└── ImmutablePokemonMasterTest.java # Комплексный набор тестов (JUnit 5 + AssertJ)
```

### 🛡️ 5 Правил создания Immutable класса, примененных в проекте:

1. **Запрет наследования (`final class`):** Класс объявлен как `public final class ImmutablePokemonMaster`, что предотвращает создание подклассов, способных переопределить методы и нарушить гарантии неизменяемости.
2. **Инкапсуляция и неизменяемость ссылок (`private final`):** Все поля объявлены строго с модификаторами `private final`.
3. **Защитное копирование в конструкторе (Defensive Copying):** При передаче внешнего объекта `Pokemon` в конструктор создается его полная независимая копия (`this.pokemon = new Pokemon(pokemon)`). Это предотвращает "взлом" состояния через изменение исходного объекта по ссылке извне.
4. **Отсутствие сеттеров (No Mutators):** Класс предоставляет только методы чтения (`getters`), полностью исключая методы модификации состояния.
5. **Защитное копирование в геттерах (Safe Read Access):** Геттер возвращает не оригинальную ссылку на внутреннее поле, а новую копию (`return new Pokemon(this.pokemon)`), предотвращая модификацию состояния через полученную ссылку.
6. **Null Safety:** Проверка на `null` в конструкторе с выбрасыванием `IllegalArgumentException`.

---

## 🧪 Тестовое покрытие (JUnit 5 + AssertJ)

Для проверки надежности защиты в проекте реализован тестовый сценарий `ImmutablePokemonMasterTest`, имитирующий попытки "взлома" состояния:
- **`shouldCreateCopyInConstructor()`** — попытка мутации покемона снаружи сразу после передачи в конструктор.
- **`shouldReturnCopyFromGetter()`** — попытка получить ссылку через `getPokemon()` и изменить поля (имя, тип, уровень).
- **`shouldThrowIllegalArgumentExceptionWhenPokemonIsNull()`** — проверка валидации входных данных.

Все утверждения написаны с использованием `org.assertj.core.api.Assertions.assertThat`, что обеспечивает читабельные сообщения об ошибках и удобный Fluent API.

---

## 🚀 Требования и инструкция по запуску

### 📋 Требования (Requirements)
- **Java Development Kit (JDK):** версия 17 или выше
- **Сборщик проектов:** Apache Maven 3.8+
- **Операционная система:** Windows / Linux / macOS

### 🛠️ Инструкция по сборке и тестированию (How to Run & Test)

1. **Клонирование репозитория:**
   ```bash
   git clone https://github.com/shadjkez0r/week1_homework.git
   cd week1_homework
   ```

2. **Сборка проекта и запуск Unit-тестов:**
   Так как проект представляет собой чистую архитектурную библиотеку с фокусом на тестируемость, проверка работы осуществляется через Maven-тесты:
   ```bash
   mvn test
   ```
   *Команда запустит `ImmutablePokemonMasterTest` и подтвердит, что класс надежно защищен от любых попыток внешней мутации.*
