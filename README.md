# erecete_kayit

Hastane ve kurumlar arası reçete kayıt ve doğrulama için bir Spring Boot servisi. Kurum ve ilaç bilgileri ayrı tablolar yerine doğrudan reçete kaydı üzerinde tutuluyor. Rest api isteği atılarak reçete kaydı, kaydedilen reçeteleri listeleme ve reçete doğrulama işlemleri yapılabilir. Kayıt edilen reçetelerin uniq bir kodu servisle geri döner daha sonra bu kod ile doğrulama işlemi de yapılabilir. Oluştrulan reçetlerin devlet sayfasında nasıl görüntülendiğini temsil eden bir frontend ekranı burdan veri çekiyor.


## kullanılanlar

* Java 17
* Spring Boot 3.3.5 
* H2 kalıcı kayıt
* Maven

## klasör yapısı

```
src/main/java/com/example/erecete_kayit/
├── EreceteKayitApplication.java
├── config/
│   └── WebConfig.java
├── entity/
│   └── Prescription.java
├── repository/
│   └── PrescriptionRepository.java
├── service/
│   └── PrescriptionService.java
└── controller/
    └── PrescriptionController.java
```

## çalıştırma

uygulamayı ayağa kaldırmak için

```
mvn spring-boot:run
```
http://localhost:8080 portunda çalışır.


## veritabanı

uygulama bellek içi H2 kullandığı için ayrı bir veri tabanı kurulumu gerektirmez örnek proje olduğu için veri tabanı kurulum yapılmadı


```
app:
  cors:
    allowed-origins: http://localhost:3000,http://localhost:5173
```

## endpointler

### reçeteler (/api/prescriptions)

* POST /api/prescriptions — yeni reçete kaydeder
### reçete kayit response
![Recete Listesi](docs/img_2.png)

* GET /api/prescriptions — tüm reçeteleri döner
* GET /api/prescriptions/{prescriptionNumber} — reçete numarasıyla tek kayıt getirir
* GET /api/prescriptions/{prescriptionNumber}/verify — reçetenin sistemde kayıtlı olup olmadığını kontrol eder
### reçete onayı
![Recete Listesi](docs/img_1.png)


### frontend reçete listesi
![Recete Listesi](docs/img.png)


Örnek POST gövdesi:

```
{
  "patientNationalId": "12345678901",
  "patientFullName": "Ahmet Yılmaz",
  "doctorFullName": "Dr. Ayşe Demir",
  "institutionName": "Şişli Etfal",
  "medicationName": "Parol 500mg",
  "dosage": "2x1",
  "quantity": 1,
  "prescriptionType": "NORMAL"
}
```

notlar

*   kodda otomatik olarak benzersiz bir prescriptionNumber numara üretir.
* issuedDate boş gelirse bugünün tarihi yazılır.


