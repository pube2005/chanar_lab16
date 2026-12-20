# Лаб 16 — Кино театрын тасалбарын үнэ

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

## Ажиллуулах орчин

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.16 (2bdd9fddda4b155ebf8000e807eb73fd829a51d5)
Maven home: C:\Users\pvrew\.vscode\extensions\oracle.oracle-java-27.0.1\nbcode\java\maven
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: C:\2026-2027 sem-1\programm hangamj chanar\lab15\jdk-17.0.21.1+2
Default locale: en_US, platform encoding: Cp1252
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

## Тест дизайн ба эхний хэмжилт

[Тестийн төлөвлөгөө](test-design.md) нь нас, өдрийн төрөл, бүлгийн хэмжээгээр 40 тохиолдлыг тодорхойлсон. [Эхний 8 тест](results/mvn-verify-start.txt) бүгд амжилттай, [JaCoCo](results/jacoco-start.csv) 18 мөрөөс 18-ыг хамарсан ч [PIT](results/pit-start.txt) 31 мутациас 23-ыг илрүүлсэн (74%).

## PR #1 — Илэрсэн алдаа

[Засварын өмнөх код](https://github.com/pube2005/chanar_lab16/blob/170e1fd/src/main/java/mn/edu/must/sqat/TicketPricing.java) дээр [48 тестээс 11 нь унав](results/mvn-test-red.txt). Амралтын өдрийн есөн тохиолдол нэг шалтгаантай.

| № | Мөр ба код | Үнийн дүрэм | Тест ба гаралт | Төрөл |
|---|---|---|---|---|
| 1 | 36 — `age <= 6` | 6 настай хүүхдийн тасалбар 5000₮ | `basePriceByAge[6]` · `expected: <5000> but was: <0>` | Үнэгүй насны дээд зааг |
| 2 | 42 — `age > 65` | 65 наснаас ахмадын үнэ 4000₮ | `basePriceByAge[16]` · `expected: <4000> but was: <10000>` | Ахмадын доод зааг |
| 3 | 55 — `price / 20` | Амралтын өдөр 20% нэмнэ. 25 настай нэг хүний үнэ 12000₮ болно. | `finalPriceByDayAndGroup[2]` · `expected: <12000> but was: <10500>` | Хувийн тооцоо |

[Шууд push хийсэн туршилтаар](results/direct-push-rejected.txt) GitHub өөрчлөлтийг PR-аар оруулах, `build` шалгалт давах шаардлага тавьсан.

## Локал шалгалт

```bash
mvn -B clean verify
mvn -B test-compile org.pitest:pitest-maven:mutationCoverage
```
