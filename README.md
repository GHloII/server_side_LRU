# LRU Server

TCP-сервер для расчёта LRU-алгоритма замещения страниц с использованием нативной C++ библиотеки

## Описание приложения

LRU Server — это серверное приложение, которое реализует алгоритм замещения страниц **LRU (Least Recently Used)** с высокой производительностью за счёт использования нативной C++ библиотеки. Сервер принимает TCP-подключения, обрабатывает JSON-запросы от клиентов и возвращает результаты расчёта алгоритма.

### Для чего создано
- Демонстрация интеграции Java и нативного кода через JNA
- Реализация многопоточного TCP-сервера
- Учебный проект для портфолио

### Основные возможности
- Многопоточный TCP-сервер (32 потока)
- Вызов C++ функций из Java через JNA
- LRU-алгоритм реализован на C++
- Обработка JSON-запросов
- Юнит-тесты

### Технологический стек
- Java 21
- Maven
- JNA
- C++ (g++)
- Gson
- JUnit 5

---

## Быстрый запуск

### Требования
- JDK 21+
- Maven 3.9+
- g++

### Запуск

**Сборка:**
```bash
mvn clean package
```

**Запуск:**
```bash
java -jar target/lru-server-1.0-SNAPSHOT-jar-with-dependencies.jar
```

---

## Структура проекта

```
server_side_LRU/
├── src/main/java/
│   ├── Main.java
│   ├── tcp/
│   │   ├── SocketServer.java
│   │   ├── ClientHandler.java
│   │   └── LruData.java
│   └── jna/
│       ├── JnaManager.java
│       ├── NativeLibrary.java
│       └── Result.java
├── src/test/java/
│   └── jna/
│       └── LruNativeLibraryTest.java
├── dinamicLibraryforLRU.cpp
└── pom.xml
```

---

## Разработка

**Сборка C++ библиотеки:**
```bash
g++ -shared -fPIC -O2 -o libnativelib.so dinamicLibraryforLRU.cpp
```

**Запуск тестов:**
```bash
mvn test
```

---

## API

**Запрос (JSON):**
```json
{
  "amount_of_pages_in_memory": 3,
  "array_of_incoming_pages": [1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5]
}
```

**Ответ:**
```
Result{interuptions=9, amount_of_pages_in_memory=3, resultArray=[3, 4, 5]}
```

---

## Устранение проблем

**Unable to load native library**
- Скомпилируйте C++ библиотеку
- Проверьте наличие `libnativelib.so` или `.dll`

**UnsatisfiedLinkError**
- Проверьте совместимость архитектуры (x86/x64)
