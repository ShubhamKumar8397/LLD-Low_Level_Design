# Factory Design Pattern 
**Pehle samjho: ye design exist kyun karta hai?**

# 🏭 Factory Patterns: Simple Factory vs Abstract Factory

> 📝 **Hinglish Notes** | ☕ Language: Java | 🎯 Level: Beginner → Interview Ready

---

## 📑 Table of Contents

| # | Topic | Emoji |
|---|-------|:-----:|
| 1 | [Ye design exist kyun karta hai?](#1--ye-design-exist-kyun-karta-hai) | 🤔 |
| 2 | [Simple Factory](#2--simple-factory) | 🍕 |
| 3 | [Abstract Factory](#3--abstract-factory) | ☁️ |
| 4 | [Dono ka comparison](#4--dono-ka-comparison) | ⚖️ |
| 5 | [Main idea (Interview)](#5--main-idea-exam--interview-ke-liye) | 🎯 |
| 6 | [Kab use NAHI karna](#6--kab-use-nahi-karna) | 🚫 |
| 7 | [Quick Revision Cheat Sheet](#7--quick-revision-cheat-sheet) | ⚡ |

---

## 1. 🤔 Ye design exist kyun karta hai?

### ❌ Problem

Normal code mein hum seedha `new` use karte hain:

```java
Upload u = new UploadToS3();
```

| # | Dikkat | Matlab |
|:-:|--------|--------|
| 1️⃣ | 🔗 **Tight coupling** | Code ek specific class (`UploadToS3`) se chipak gaya |
| 2️⃣ | 😰 **Change karna mushkil** | Kal Azure chahiye to har jagah `new UploadToAzure()` likhna padega |
| 3️⃣ | 📋 **Duplicate if/else** | Har jagah same `if(type == ...)` copy-paste. Naya type aaya to 10 jagah edit karo |

### 💡 Main Idea (sabse important line)

> **Object banane ka kaam alag jagah (factory) ko de do.**
> **Client sirf interface se baat kare, concrete class se nahi.**

### 🍕 Real Life Analogy

```
   👤 Tum                    🏪 Pizza Shop (Factory)              🍕 Pizza
┌─────────┐   "Ek Margherita   ┌───────────────────┐   deta hai  ┌─────────┐
│ Customer│ ─────dena"───────► │ Dough + Oven +    │ ──────────► │Margherita│
└─────────┘                    │ Recipe (hidden)   │             └─────────┘
                               └───────────────────┘
```

Tumhe dough, oven, recipe se matlab nahi. Kal kitchen recipe badal de, tumhe farak nahi padta. ✅

---

## 2. 🍕 Simple Factory

### 📖 Definition (English)

> **A Simple Factory is a class with one method that creates and returns objects of different types based on the input it receives. The client does not use `new` directly.**

### 🗣️ Hinglish mein

Ek class hoti hai, usme ek method hota hai. Tum batate ho **"mujhe kaunsa type chahiye"** (jaise `"aws"`), aur wo sahi object bana ke de deta hai.

### 🧩 Diagram

```
                    ┌──────────────────────┐
  "aws"  ─────────► │    UploadFactory     │
  "azure" ────────► │   create(String)     │
                    └──────────┬───────────┘
                               │ returns
                 ┌─────────────┴─────────────┐
                 ▼                           ▼
          ┌─────────────┐             ┌──────────────┐
          │ UploadToS3  │             │ UploadToAzure│
          └─────────────┘             └──────────────┘
                 ╲                           ╱
                  ╲___ both implement ______╱
                          Upload (interface)
```

```mermaid
flowchart LR
    C["👤 Client"] -->|"create('aws')"| F["🏭 UploadFactory"]
    F -->|returns| U["Upload (interface)"]
    U -.-> S3["UploadToS3"]
    U -.-> AZ["UploadToAzure"]
```

### 💻 Code

```java
class UploadFactory {
    static Upload create(String type) {
        if (type.equals("aws"))   return new UploadToS3();
        if (type.equals("azure")) return new UploadToAzure();
        throw new IllegalArgumentException("Invalid type");
    }
}

// Client
Upload u = UploadFactory.create("aws");   // client ko class ka naam nahi pata 🎉
```

### 🔑 Key Points

- 📌 Ye **GoF ka official pattern nahi hai**, ek simple technique hai
- 1️⃣ **Ek hi type ka product** banata hai (sirf `Upload`)
- 😊 Sabse **easy** aur sabse **zyada use** hone wala
- ⚠️ **Kamzori:** Naya type aaya to factory ke andar `if/else` edit karna padta hai (Open/Closed Principle thoda tootta hai)

### ✅ Kab use karein

| ✔️ Situation | 💬 Example |
|-------------|-----------|
| Ek cheez ke multiple types | Email / SMS / Push notification |
| Creation logic ek jagah rakhna hai | Payment processor selection |
| Project chhota ya medium hai | Small to medium apps |

---

## 3. ☁️ Abstract Factory

### 📖 Definition (English)

> **Abstract Factory provides an interface for creating families of related objects without specifying their concrete classes.**

### 🗣️ Hinglish mein

Yahan sirf ek object nahi, **related objects ka poora set (family)** banta hai. Factory **guarantee** deti hai ki set ke saare objects **ek hi family** ke honge. **Mix nahi honge.** 🔒

### 📦 Tumhare code ka example

| 🏭 Factory | 📤 Upload | 📬 Queue |
|-----------|-----------|----------|
| 🟢 `AwsServiceFactory` | `UploadToS3` | `AwsQueueService` |
| 🔵 `AzureServiceFactory` | `UploadToAzure` | `AzureQueueService` |

> ✅ AWS factory loge to **S3 + AWS Queue** hi milegi.
> ❌ Kabhi bhi **S3 ke saath Azure Queue** nahi aayegi.

### 🧩 Diagram

```
                         👤 Client (main)
                               │
                               ▼
                   ┌───────────────────────┐
                   │  CloudFactoryProvider │  ← "aws" / "azure"
                   └───────────┬───────────┘
                               │ returns
                               ▼
                   ┌───────────────────────┐
                   │ UploadQueueService    │  ← Abstract Factory
                   │ «interface»           │
                   └───────────┬───────────┘
              ┌────────────────┴────────────────┐
              ▼                                 ▼
   ┌─────────────────────┐          ┌─────────────────────┐
   │ 🟢 AwsServiceFactory │          │ 🔵 AzureServiceFactory│
   └──────────┬──────────┘          └──────────┬──────────┘
        creates│                          creates│
     ┌────────┴────────┐               ┌────────┴────────┐
     ▼                 ▼               ▼                 ▼
 UploadToS3    AwsQueueService   UploadToAzure   AzureQueueService
```

```mermaid
classDiagram
    direction TB
    class UploadQueueService {
        <<interface>>
        +uploadObject() Upload
        +queueService() Queue
    }
    class Upload { <<interface>> +upload(String) }
    class Queue { <<interface>> +makeQueue() }
    UploadQueueService <|.. AwsServiceFactory
    UploadQueueService <|.. AzureServiceFactory
    Upload <|.. UploadToS3
    Upload <|.. UploadToAzure
    Queue <|.. AwsQueueService
    Queue <|.. AzureQueueService
    AwsServiceFactory ..> UploadToS3 : creates
    AwsServiceFactory ..> AwsQueueService : creates
    AzureServiceFactory ..> UploadToAzure : creates
    AzureServiceFactory ..> AzureQueueService : creates
    CloudFactoryProvider ..> UploadQueueService : returns
```

### 🏗️ Structure (4 Parts)

| # | Part | Tumhare code mein | Kaam |
|:-:|------|-------------------|------|
| 1️⃣ | **Abstract Products** | `Upload`, `Queue` | Products ka contract |
| 2️⃣ | **Concrete Products** | `UploadToS3`, `AzureQueueService` ... | Actual kaam karne wali classes |
| 3️⃣ | **Abstract Factory** | `UploadQueueService` | Batata hai **kya-kya** banana hai |
| 4️⃣ | **Concrete Factories** | `AwsServiceFactory`, `AzureServiceFactory` | **Actual** banate hain |

### 💻 Code (short)

```java
interface UploadQueueService {
    Upload uploadObject();
    Queue queueService();
}

class AwsServiceFactory implements UploadQueueService {
    public Upload uploadObject() { return new UploadToS3(); }
    public Queue queueService()  { return new AwsQueueService(); }
}

// Client
UploadQueueService f = CloudFactoryProvider.getFactory("aws");
f.uploadObject().upload("/file");
f.queueService().makeQueue();
```

### 🔑 Key Points

- 📌 Ye **GoF ka official pattern hai**
- 👨‍👩‍👧‍👦 **Multiple related products** ki family banata hai
- ➕ Naya provider (GCP) add karna ho to **sirf nayi classes** banao. Purana code **touch nahi** karna padta ✅
- ⚠️ **Kamzori 1:** Classes bahut zyada ho jaati hain
- ⚠️ **Kamzori 2:** Naya product type (jaise `Database`) add karna ho to **saari factories** edit karni padti hain

### ✅ Kab use karein

| ✔️ Situation | 💬 Example |
|-------------|-----------|
| Products saath kaam karte hain aur match hone chahiye | Storage + Queue (same cloud) |
| Cloud providers | ☁️ AWS / Azure / GCP |
| UI themes | 🎨 Dark / Light, Windows / Mac ke Button + Checkbox |
| Database families | 🗄️ MySQL / PostgreSQL ke Connection + Command + Reader |

---

## 4. ⚖️ Dono ka comparison

| 📌 Point | 🍕 Simple Factory | ☁️ Abstract Factory |
|---------|-------------------|--------------------|
| **Kya banata hai** | **Ek** product | Related products ki **family** |
| **Kaise** | Ek class + `if/switch` | Interface + multiple factory classes |
| **GoF pattern?** | ❌ Nahi | ✅ Haan |
| **Naya type add** | Factory **edit** karni padti hai | Nayi factory class **bana do** |
| **Complexity** | 🟢 Kam | 🔴 Zyada |
| **Classes ki ginti** | Kam | Zyada |
| **Consistency guarantee** | ❌ Nahi | ✅ Haan |
| **Example** | `NotificationFactory` | `AwsFactory` (Storage + Queue) |

### 🧠 Yaad rakhne ka trick

| Pattern | Bolo aise |
|---------|-----------|
| 🍕 **Simple Factory** | *"Mujhe **ek** cheez do"* |
| ☁️ **Abstract Factory** | *"Mujhe **ek puri matching family** do"* |

---

## 5. 🎯 Main idea (Exam / Interview ke liye)

| # | Principle | Matlab |
|:-:|-----------|--------|
| 1️⃣ | **Creation aur usage alag karo** | Banane ka kaam factory ka, use karne ka kaam client ka |
| 2️⃣ | **Interface se program karo** | Concrete class se nahi (**Dependency Inversion** 🔄) |
| 3️⃣ | **Naya type add karo bina purana code tode** | **Open/Closed Principle** 🔓 |
| 4️⃣ | **Consistency** | Abstract Factory family ko mix hone se bachata hai 🔒 |

### 🎤 Interview mein ek line mein bolna ho to

> **"Simple Factory ek product ko `if/else` se banata hai. Abstract Factory related products ki poori family banata hai aur consistency guarantee karta hai."**

---

## 6. 🚫 Kab use NAHI karna

| ❌ Situation | 💡 Kya karein |
|-------------|--------------|
| Sirf **ek hi class** hai aur future mein variation nahi aayega | Seedha `new` use karo |
| Chhota project hai | Abstract Factory **over-engineering** hoga |

> 📏 **Rule of thumb:**
> Pehle **Simple Factory** se start karo 🟢
> Jab products ki **family** banane ki zarurat aaye, tab **Abstract Factory** pe jao 🔵

---

## 7. ⚡ Quick Revision Cheat Sheet

```
┌──────────────────────────────────────────────────────────────┐
│  🍕 SIMPLE FACTORY            │  ☁️ ABSTRACT FACTORY          │
├───────────────────────────────┼──────────────────────────────┤
│  1 class + 1 method           │  Interface + many factories  │
│  1 product type               │  Family of related products  │
│  if/else inside               │  Each factory = 1 family     │
│  Not GoF                      │  GoF pattern                 │
│  Easy 🟢                      │  Complex 🔴                  │
│                               │                              │
│  "Ek cheez do"                │  "Puri family do"            │
└──────────────────────────────────────────────────────────────┘
```

### ✅ Last-minute checklist

- [ ] `new` seedha client mein nahi likhna
- [ ] Client sirf **interface** jaanta hai
- [ ] Ek type → **Simple Factory**
- [ ] Matching family → **Abstract Factory**
- [ ] SOLID: **O** (Open/Closed), **D** (Dependency Inversion), **S** (Single Responsibility)

---

⭐ **Pro tip:** Interview mein jab bhi "type X, Y, Z" aur `if/else` dikhe, bolo:
*"Main interface, concrete implementations aur ek factory banaunga, taaki naya type add karne par purana code modify na ho."*

# UML Diagram For Abstract Factory Code
<img src="../Z-DocumentsFoder/Factory_Design_pattern/abstract_factory_cloud_uml_class_diagram.svg" alt="Vehicle inheritance">


