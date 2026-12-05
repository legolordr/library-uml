# Практическая работа по UML «Библиотека» (ПрИ-201)

Код на Java находится в [`src/library`](src/library). Диаграммы классов и объектов с обоснованиями связей находятся в файле [UML-PrI-201.drawio](UML-PrI-201.drawio), который можно открыть в diagrams.net.

## Связи

| Связь | Вид | Мультипликаторы |
|---|---|---|
| `Author`, `Member` → `Person` | наследование | |
| `Book` → `IBorrowable` | реализация | |
| `Member` → `IBorrowable` | зависимость (параметр `canBorrow`) | |
| `Book` ◇ `Author` | агрегация | `0..*` / `0..*` |
| `Member` ◆ `Loan` | композиция | `1` / `0..*` |
| `Member` ◆ `Reservation` | композиция | `1` / `0..*` |
| `Loan` → `Book` | ассоциация | `0..*` / `1` |
| `Reservation` → `Book` | ассоциация | `0..*` / `1` |

## Запуск

```bash
javac -d out src/library/*.java && java -cp out library.Main
```
