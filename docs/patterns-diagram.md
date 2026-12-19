# Диаграмма классов (Singleton и Strategy)

```mermaid
classDiagram
    %% Паттерн Singleton (Одиночка)
    class Config {
        <<Одиночка>>
        -static Config instance
        -String divisionName
        -Config()
        +static Config getInstance()
        +getDivisionName() String
    }

    %% Паттерн Strategy (Стратегия)
    class TariffStrategy {
        <<Стратегия>>
        <<interface>>
        +cost(int wagons) double
    }

    class StandardTariff {
        <<Конкретная стратегия>>
        +cost(int wagons) double
    }

    class DiscountTariff {
        <<Конкретная стратегия>>
        +cost(int wagons) double
    }

    TariffStrategy <|.. StandardTariff : реализует
    TariffStrategy <|.. DiscountTariff : реализует