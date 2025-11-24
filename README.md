# Лабораторна робота: Анотації та Рефлексія

**Мета:** Опанувати створення власних анотацій (`RetentionPolicy.RUNTIME`) та реалізувати механізм валідації об'єктів за допомогою Java Reflection API.

---

## 1. Реалізовані Анотації

Створено дві анотації з параметрами за замовчуванням:

### `@Required`
Позначає поля, які не можуть бути `null` або порожніми рядками.
* **Параметр:** `message` (дефолт: "Поле є обов'язковим...").
* **Target:** `FIELD`.
* **Retention:** `RUNTIME`.

### `@Range`
Перевіряє, чи входить числове значення у заданий діапазон.
* **Параметри:** `min` (0), `max` (Integer.MAX_VALUE), `message`.

---

## 2. Реалізація Валідатора (Reflection API)

Клас `Validator` використовує рефлексію для аналізу об'єктів під час виконання:
1.  Отримує клас об'єкта: `obj.getClass()`.
2.  Перебирає всі поля: `getDeclaredFields()`.
3.  Відкриває доступ до приватних полів: `setAccessible(true)`.
4.  Перевіряє наявність анотацій: `isAnnotationPresent()`.
5.  Зчитує значення та параметри анотацій, порівнює їх і формує список помилок.

```java
// Фрагмент логіки валідатора
if (field.isAnnotationPresent(Range.class)) {
    Range annotation = field.getAnnotation(Range.class);
    double numValue = ((Number) value).doubleValue();
    if (numValue < annotation.min() || numValue > annotation.max()) {
        errors.add(...);
    }
}