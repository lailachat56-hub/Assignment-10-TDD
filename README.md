# الواجب العاشر – هندسة البرمجيات

## فكرة الواجب

تطبيق منهجية التطوير الموجّه بالاختبارات (TDD) على دالة التحقق من صحة صيغة البريد الإلكتروني في نظام Mentcare.

## الأدوات المستخدمة

- Java
- JUnit 4
- GitHub Codespaces

## ملفات المشروع

- `EmailValidator.java`: دالة التحقق من البريد الإلكتروني.
- `EmailValidatorTest.java`: يحتوي على ثماني حالات اختبار.

## مراحل التنفيذ

### 1. المرحلة الحمراء (Red)

كتابة الاختبارات قبل تنفيذ منطق الدالة.

النتيجة: نجاح 7 اختبارات وفشل اختبار واحد.

### 2. المرحلة الخضراء (Green)

تنفيذ دالة التحقق باستخدام شروط Java الأساسية.

النتيجة: نجاح جميع الاختبارات الثمانية.

### 3. إعادة التنظيم (Refactor)

تحسين الكود ودمج الشروط المتكررة دون تغيير وظيفة الدالة.

النتيجة: نجاح جميع الاختبارات الثمانية.

## طريقة التشغيل

يتطلب تشغيل الاختبارات لغة Java ومكتبتي JUnit 4.13.2 وHamcrest 1.3.

تحميل المكتبات:

```bash
curl -fL https://repo.maven.apache.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar -o junit-4.13.2.jar
curl -fL https://repo.maven.apache.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar -o hamcrest-core-1.3.jar
```

ترجمة الكود:

```bash
javac -cp ".:junit-4.13.2.jar:hamcrest-core-1.3.jar" EmailValidator.java EmailValidatorTest.java
```

تشغيل الاختبارات:

```bash
java -cp ".:junit-4.13.2.jar:hamcrest-core-1.3.jar" org.junit.runner.JUnitCore EmailValidatorTest
```

## النتيجة النهائية

تم تطبيق مراحل TDD الثلاث بنجاح، والتحقق من القواعد الأساسية لصيغة البريد الإلكتروني، مع نجاح جميع الاختبارات بعد إعادة تنظيم الكود.
