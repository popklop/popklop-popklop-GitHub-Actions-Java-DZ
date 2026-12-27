# Text Analyzer

Небольшое консольное приложение на Java 17. Оно считает количество символов, слов и строк в переданном тексте.

## Требования

- JDK 17 или новее
- Maven 3.8 или новее

## Сборка и тестирование

```bash
mvn clean verify
```

Готовый JAR появится в `target/text-analyzer-1.0.0.jar`.

## Запуск

```bash
java -jar target/text-analyzer-1.0.0.jar "Hello world. Java is ready."
```

## GitHub Actions

Workflow находится в `.github/workflows/ci-cd.yml`. Он запускается при каждом push, при pull request и вручную. Зависимости Maven кэшируются между запусками, а собранный JAR загружается как артефакт workflow.

Для публикации JAR в GitHub Releases создайте и отправьте тег версии:

```bash
git tag v1.0.0
git push origin v1.0.0
```
