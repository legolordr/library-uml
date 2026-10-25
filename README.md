# Практическая работа: диаграмма классов и объектов — «Библиотека» (ПрИ-201)

Код на Java: `src/library/*.java`. Диаграммы рисуются отдельно.

## Связи

| Связь | Вид | Мультипликаторы |
|---|---|---|
| `Author`, `Member` → `Person` | наследование | — |
| `Book` → `IBorrowable` | реализация | — |
| `Member` → `IBorrowable` | зависимость (параметр `canBorrow`) | — |
| `Book` ◇— `Author` | агрегация | `0..*` — `1..*` |
| `Member` ◆— `Loan` | композиция | `1` — `0..*` |
| `Member` ◆— `Reservation` | композиция | `1` — `0..*` |
| `Loan` → `Book` | ассоциация | `0..*` — `1` |
| `Reservation` → `Book` | ассоциация | `0..*` — `1` |

## Запуск

```bash
javac -d out src/library/*.java && java -cp out library.Main
```
