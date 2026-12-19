# Лаб 15: Git workflow, PR review ба CI

- **Овог нэр:** Т.Төгөлдөр
- **Оюутны код:** B242270050
- **GitHub:** Tuguldur15
- **Хувилбар:** ганцаарчилсан (хамтрагчгүй), тиймээс review-ийг 1+ цагийн завсарлагатай өөрөө "өөр хүний нүдээр" хийж, AI review-ээр нөхсөн (`review-ai.md`)

## Орчин (`results/versions.txt`)

Локал дээр Java 25 ашигласан. CI нь `ci.yml`-д заасан JDK дээр ажилласан.

```text
java version "25.0.2" 2026-01-20 LTS
Java(TM) SE Runtime Environment (build 25.0.2+10-LTS-69)
Java HotSpot(TM) 64-Bit Server VM (build 25.0.2+10-LTS-69, mixed mode, sharing)
Apache Maven 3.10.0 (c43a36b8d67be7e0805a411bc0898af1a51f5472)
Maven home: /opt/homebrew/Cellar/maven/3.10.0/libexec
Java version: 27.0.1.0.3, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk/27.0.1.0.3/libexec/openjdk.jdk/Contents/Home
Default locale: en_MN, platform encoding: UTF-8, time zone: Asia/Ulaanbaatar
OS name: "mac os x", version: "26.0", arch: "aarch64", family: "mac"
```

## Хэсэг 1: Хамгаалагдсан main

Ruleset `protect-main` (Settings → Rules → Rulesets), Enforcement: Active, Target: `main`:

- Require a pull request before merging (Required approvals: 0, ганцаараа тул)
- Require status checks to pass: `build`, Require branches to be up to date: идэвхтэй
- Block force pushes (`non_fast_forward`)
- Restrict deletions
- Bypass list: хоосон

`main` руу шууд push хийхэд татгалзсан гаралт (`results/direct-push-rejected.txt`):

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.        
remote: Review all repository rules at https://github.com/Tuguldur15/lab15-sqat/rules?ref=refs%2Fheads%2Fmain        
remote: 
remote: - Changes must be made through a pull request.        
remote: 
remote: - Required status check "build" is expected.        
remote: 
To https://github.com/Tuguldur15/lab15-sqat.git
 ! [remote rejected] main -> main (push declined due to repository rule violations)
error: failed to push some refs to 'https://github.com/Tuguldur15/lab15-sqat.git'
```

Тэмдэглэл: `results/versions.txt` болон `results/mvn-verify-start.txt` нь ruleset тохируулахаас өмнөх эхний commit-д орсон. Бусад бүх өөрчлөлт PR-аар орсон.

## Хэсэг 2-3: PR #1 ба review

PR #1: https://github.com/Tuguldur15/lab15-sqat/pull/1 (multiply, divide, тестүүдтэй, `assertThrows`-той)

Review: 1 цаг гаруй завсарласны дараа өөрийн PR-ыг checklist-ээр шалгаж, мөр дээр 3 сэтгэгдэл бичсэн. Засвар нь commit `b77d341`.

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| Starter-ийн `addNegative`, `subtractNegativeResult` тестүүд устсан, сөрөг тооны хилийн тохиолдол тестгүй болсон | Тест | Зассан: тестүүд болон `@DisplayName`-г сэргээж, multiply 3, divide 3 тестийг тус тусад нь хуваасан (b77d341) |
| Алдааны мессеж "Division by zero" нь starter-ийн "0-д хуваах боломжгүй"-тай таарахгүй | Нийцэл, хэв маяг | Зассан: мессежийг starter-ийн дагуу болгосон (b77d341) |
| `subtract`-ийн Javadoc устсан, шинэ методуудад Javadoc байхгүй | Баримтжуулалт | Зассан: класс, add, subtract-ийн Javadoc-ийг сэргээж, multiply/divide-д нэмсэн (b77d341) |

AI review (`review-ai.md`): AI-ийн 6 олдвороос 5-ыг хүлээн зөвшөөрч зассан, 1-ийг (int overflow) энэ PR-ын хүрээнээс гадуур гэж няцаасан.

## Хэсэг 4: PR #2, зориуд улаан CI

PR #2: https://github.com/Tuguldur15/lab15-sqat/pull/2

| Commit | Агуулга | CI | Унасан хаалга |
|---|---|---|---|
| `0b6712d` | `Percent_Of` зориуд муу хувилбар | улаан | Checkstyle (6 зөрчил) |
| `a16dd96` | Хэв маягийг зассан, тест нэмээгүй | улаан | JaCoCo хамрал |
| `a2621da` | `percentOf`-д 2 тест (b == 0 салаатай) | ногоон | байхгүй |

Улаан CI байх үед merge товч түгжигдсэн. Дараах мөрүүд `results/` файлуудаас авсан.

1-р commit, Checkstyle (`results/pr2-1-checkstyle.txt`):

```text
[ERROR] BUILD FAILURE
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-checkstyle-plugin:3.3.1:check (checkstyle-check) on project lab15-review-ci: You have 6 Checkstyle violations. -> [Help 1]
```

2-р commit, JaCoCo (`results/pr2-2-coverage.txt`):

```text
[INFO] You have 0 Checkstyle violations.
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
[ERROR] BUILD FAILURE
```

3-р commit, ногоон (`results/pr2-3-green.txt`):

```text
[INFO] Tests run: 12, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.029 s -- in mn.edu.must.sqat.CalculatorTest
[INFO] Tests run: 12, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

**Яагаад эхний логт JaCoCo гараагүй вэ?** Maven build нь lifecycle-ийн үе шатуудыг дарааллаар ажиллуулдаг: `validate` → `compile` → `test` → `package` → `verify`. Checkstyle-ийн `check` нь `validate` үе шатанд бүртгэгдсэн тул хамгийн түрүүнд ажиллаж, зөрчил олдвол build тэнд зогсдог. Тест (`test`) болон JaCoCo-гийн `check` (`verify` үе шат) хүртэл хүрдэггүй. Тиймээс хэв маягийг зассны дараа л тестүүд ажиллаж, JaCoCo-гийн хаалга (хамрал 0.70 < 0.80) харагдсан.

## Дүгнэлт

Review нь CI барьж чадахгүй зүйлийг олсон: CI ногоон байсан ч starter-ийн сөрөг тооны тестүүд устсан, алдааны мессеж starter-ийн тодорхойлолтоос зөрсөн, Javadoc арилсан байсныг зөвхөн diff уншсаны дараа олж харсан. Эдгээр нь "тест ногоон, хамрал хангалттай" байхад ч мэдээлэл алдагдсан тохиолдол юм. Харин CI хүн нүдээр найдвартай барьж чадахгүй зүйлийг барьсан: Checkstyle-ийн 6 зөрчил, хамрал 0.70 болж буурсныг хэн ч review дээр тоолж чадахгүй, CI нь commit бүр дээр үүнийг автоматаар шалгасан. PR #2 жижиг (нэг метод) байсан тул алдаа хаана байгаа нь шууд мэдэгдэж, 3 жижиг commit-ээр түргэн засагдсан. Харин PR #1 нь хамааралгүй өөрчлөлт (устсан тест, Javadoc) агуулсан тул review хийхэд хүнд байсан. Энэ нь "жижиг PR, түргэн эргэлт" зарчмыг өөрийн туршлагаар батлав. Ганцаараа ажиллахад "өөр хүний нүдээр" харахад цаг завсарлах шаардлагатай байсан, жинхэнэ хамтрагчийн review үүнийг бодвол илүү үр дүнтэй байх байсан. Энэ процессыг курсын төслүүддээ хэрэглэнэ, ялангуяа main-ийг ruleset-ээр хамгаалж, CI-ийн хаалгыг эхнээс нь тохируулах нь хожим засах хугацааг хэмнэнэ.
