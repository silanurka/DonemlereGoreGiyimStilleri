# 👕 Dönemlere Göre Giyim Stilleri – Java OOP Projesi

Bu proje, Nesne Tabanlı Programlama (OOP) dersi kapsamında Java dili kullanılarak geliştirilmiş
bir **konsol tabanlı giyim stilleri uygulamasıdır**.

Amaç, farklı dönemlere ait giyim stillerini (70’ler, 80’ler, 90’lar, 2000’ler)
nesne tabanlı yaklaşımla modellemek ve kullanıcıya etkileşimli bir deneyim sunmaktır.

---

## 🎯 Projenin Amacı

- Nesne tabanlı programlama prensiplerini gerçek hayata yakın bir senaryo ile uygulamak
- Abstract class, interface, inheritance, polymorphism gibi OOP kavramlarını pekiştirmek
- Dosya işlemleri ve kullanıcı etkileşimi içeren bir Java uygulaması geliştirmek

---

## 🧩 Kullanılan OOP Kavramları

Bu projede aşağıdaki OOP kavramları aktif olarak kullanılmıştır:

- **Abstract Class** → Giyim stillerinin ortak yapısı
- **Inheritance (Kalıtım)** → Dönemlere göre stil sınıfları
- **Polymorphism (Çok Biçimlilik)** → Stil açıklamalarının farklı şekillerde çalışması
- **Method Overloading** → Aynı metodun farklı parametrelerle kullanımı
- **Interface** → Kombin oluşturma davranışı
- **Enum** → Stil detaylarının yönetimi
- **Exception Handling** → Geçersiz kullanıcı girişlerinin kontrolü
- **Static Metotlar** → Dosya yazma ve konsol tasarımı
- **Admin / User Ayrımı** → Yetkiye dayalı işlem kontrolü

---

## 👤 Kullanıcı Rolleri

### 👤 User
- Ad ve yaş bilgisi girer
- Dönemlere göre giyim stili seçer
- Seçilen stilin açıklamasını ve kombinini görüntüler

### 🛠️ Admin
- Kullanıcı işlemlerini log dosyasına kaydeder
- Tarih–saat bilgisi ile detaylı işlem takibi yapar

---

## 🖥️ Uygulama Nasıl Çalışır?

1. Program başlatılır
2. Kullanıcıdan ad ve yaş bilgisi alınır
3. Giyim stili menüsü görüntülenir
4. Seçilen döneme ait stil nesnesi oluşturulur
5. Stil açıklamaları ve kombin bilgileri ekrana yazdırılır
6. Admin aktifse işlemler dosyaya loglanır

---

## 🗂️ Log Sistemi

Uygulamada yapılan işlemler `stil_log.txt` dosyasına kaydedilir.

Örnek log çıktısı:


---

## 🚀 Projeyi Çalıştırma

1. Projeyi GitHub üzerinden klonlayın:
git clone https://github.com/kullaniciadi/projeadi.git

2. Projeyi Java destekli bir IDE’de açın  
(IntelliJ IDEA, Eclipse veya VS Code önerilir)

3. `Main.java` dosyasını çalıştırın

---

## 👩‍💻 Proje Ekibi

Bu proje 4 kişilik bir ekip tarafından geliştirilmiştir:

- Sıla Nur Kaya  
- (Ekip Üyesi 2)  
- (Ekip Üyesi 3)  
- (Ekip Üyesi 4)  

---

## 📌 Not

Bu proje eğitim amaçlı olarak geliştirilmiştir.
Nesne Tabanlı Programlama dersinde öğrenilen kavramları
pekiştirmek amacıyla hazırlanmıştır.
