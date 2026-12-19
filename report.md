# Отчёт по лабораторной работе № 5: Паттерны проектирования

- **Студент:** Маслюкова Анастасия Алексеевна
- **Группа:** ГИ-41
- **GitHub:** `nastiamaslyukova`
- **Ветка:** `lab5-maslyukova`
- **Номер по списку:** 15 (вариант 3)

## 1. Цель работы

Изучить и проанализировать применение четырёх базовых паттернов проектирования (**Singleton**, **Factory**, **Observer**, **Strategy**) в учебном Java-проекте `stations-patterns`, выполнить рефакторинг вывода отчётов с использованием шаблона **Strategy**, добавить поддержку формата `json` и проверить работу проекта модульными тестами.

## 2. Поиск и анализ шаблонов проектирования

### 2.1. Singleton (Одиночка)

- **Класс:** `Config`
- **Фрагмент кода:**

```java
private static Config instance;

private Config() {
}

public static Config getInstance() {
    if (instance == null) {
        instance = new Config();
    }
    return instance;
}