# Lab3 Team – FizzBuzz (CP353004 Software Engineering 2/2569)

โปรแกรม Java แสดงผลเลข 1–100 โดย
- ผลคูณของ 3 แสดง `Fizz`
- ผลคูณของ 5 แสดง `Buzz`
- ผลคูณของทั้ง 3 และ 5 แสดง `FizzBuzz`

พัฒนาแบบ Test-driven development (TDD) ด้วย JUnit 5 ซอร์สโค้ดอยู่ในโฟลเดอร์ `Project/`

## Run tests
```
cd Project
javac -d out -cp lib/junit.jar src/*.java test/*.java
java -jar lib/junit.jar execute -cp out --scan-classpath
```
