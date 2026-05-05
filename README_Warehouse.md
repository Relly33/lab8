# Агуулахын Систем (Warehouse Management System)

## Тойм (Overview)

Байгууллагын агуулахын удирдлагын системийн объект хандалтат загвар.
Нярав агуулахад бараа орлого, зарлагаар бүртгэж, тайлан харж,
тооллого хийх үйлдлүүдийг Java классуудаар загварчилсан.

> **Тэмдэглэл:** Функцүүдийн биед зөвхөн `System.out.println` бичсэн —
> энэ нь OOP загварыг дүрсэлсэн даалгаврын шаардлагын дагуу.

---

## Файлын бүтэц (File Structure)

```
Warehouse/
├── src/
│   ├── Main.java                ← Эхлүүлэх цэг. Жишээ өгөгдөл үүсгэж ажиллуулна.
│   ├── Warehouse.java           ← Агуулах (үндсэн класс)
│   ├── Storekeeper.java         ← Нярав (бүх үйлдлийг гүйцэтгэгч)
│   ├── Product.java             ← Бараа
│   ├── DocumentLine.java        ← Падааны мөр (нэг бараа + тоо)
│   ├── ReceiptDocument.java     ← Орлогын падаан
│   ├── IssueDocument.java       ← Зарлагын падаан
│   ├── StockCount.java          ← Тооллого
│   ├── StockReport.java         ← Нөөцийн тайлан
│   ├── StorekeeperReport.java   ← Няравын тайлан
│   └── Person.java              ← Хүн (нийлүүлэгч / хүлээн авагч)
└── README.md
```

---

## Классуудын тайлбар (Class Descriptions)

### `Product` — Бараа
| Талбар | Төрөл | Тайлбар |
|---|---|---|
| name | String | Барааны нэр |
| code | String | Барааны код |
| unit | String | Хэмжих нэгж |
| currentStock | int | Одоогийн үлдэгдэл |

---

### `Person` — Хүн
Орлогын падаанд **хүлээлгэн өгсөн хүн**, зарлагын падаанд **хүлээн авсан хүн**.
| Талбар | Төрөл | Тайлбар |
|---|---|---|
| name | String | Нэр |
| role | String | Үүрэг |

---

### `DocumentLine` — Падааны мөр
Орлого болон зарлагын падааны нэг барааны мөр. `Product`-тай бүрдмэл харьцаатай.
| Талбар | Төрөл | Тайлбар |
|---|---|---|
| product | Product | Бараа |
| quantity | int | Тоо ширхэг |

---

### `ReceiptDocument` — Орлогын падаан
Бараа хүлээн авах үед үйлдэгдэх баримт.
| Талбар | Төрөл | Тайлбар |
|---|---|---|
| date | String | Хүлээн авсан огноо |
| sender | Person | Хүлээлгэн өгсөн хүн |
| receiver | Storekeeper | Хүлээн авсан нярав |
| lines | ArrayList\<DocumentLine\> | Барааны мөрүүд |

---

### `IssueDocument` — Зарлагын падаан
Бараа гаргах үед үйлдэгдэх баримт. `ReceiptDocument`-тэй эсрэг үйлдэлтэй.
| Талбар | Төрөл | Тайлбар |
|---|---|---|
| date | String | Зарлагадсан огноо |
| recipient | Person | Хүлээн авсан хүн |
| issuer | Storekeeper | Зарлага гаргасан нярав |
| lines | ArrayList\<DocumentLine\> | Барааны мөрүүд |

---

### `StockCount` — Тооллого
Нэг барааны бодит тоо хэмжээг бүртгэж, системийн үлдэгдэлтэй харьцуулна.
| Талбар | Төрөл | Тайлбар |
|---|---|---|
| product | Product | Тоолсон бараа |
| date | String | Тооллого хийсэн огноо |
| actualQuantity | int | Бодит тоо хэмжээ |
| expectedQuantity | int | Байвал зохих үлдэгдэл |
| difference | int | Илүүдэл (+) / дутагдал (-) |

---

### `StockReport` — Нөөцийн тайлан
Агуулах дахь барааны одоогийн үлдэгдлийг харуулна.
| Үйлдэл | Тайлбар |
|---|---|
| generateAll() | Бүх барааны нөөц |
| generateByProducts() | Сонгосон барааны нөөц |

---

### `StorekeeperReport` — Няравын тайлан
Тодорхой хугацааны эхний үлдэгдэл, орлого, зарлага, эцсийн үлдэгдлийг харуулна.
| Талбар | Төрөл | Тайлбар |
|---|---|---|
| startDate | String | Тайлангийн эхлэх огноо |
| endDate | String | Тайлангийн дуусах огноо |
| warehouse | Warehouse | Ямар агуулахын тайлан |

---

### `Storekeeper` — Нярав
Агуулахыг хариуцаж бүх үйлдлийг гүйцэтгэх гол класс.
| Үйлдэл | Тайлбар |
|---|---|
| receiveGoods() | Орлогын падаан үйлдэж бараа хүлээн авах |
| issueGoods() | Зарлагын падаан үйлдэж бараа гаргах |
| viewStockReport() | Нөөцийн тайлан харах |
| viewOwnReport() | Өөрийн тайлан харах |
| doStockCount() | Тооллого хийх |

---

### `Warehouse` — Агуулах
Бүх обьектуудыг нэгтгэсэн үндсэн класс.
| Талбар | Төрөл | Тайлбар |
|---|---|---|
| name | String | Агуулахын нэр |
| storekeeper | Storekeeper | Хариуцсан нярав |
| products | ArrayList\<Product\> | Бараанууд |
| receipts | ArrayList\<ReceiptDocument\> | Орлогын падааны түүх |
| issues | ArrayList\<IssueDocument\> | Зарлагын падааны түүх |
| stockCounts | ArrayList\<StockCount\> | Тооллогын түүх |

---

## Бүрдмэл харьцааны диаграм (Composition Diagram)

```
Warehouse
  ├── Storekeeper
  ├── ArrayList<Product>
  ├── ArrayList<ReceiptDocument>
  │     ├── Person (sender)
  │     └── ArrayList<DocumentLine>
  │             └── Product
  ├── ArrayList<IssueDocument>
  │     ├── Person (recipient)
  │     └── ArrayList<DocumentLine>
  │             └── Product
  └── ArrayList<StockCount>
        └── Product
```

---

## Ажиллуулах заавар (How to Run)

```powershell
# src хавтас руу орох
cd C:\таны\Warehouse\src

# Бүх файлыг compile хийх
javac *.java

# Ажиллуулах
java Main
```

---

## Нэр үг / Үйл үгийн шинжилгээ (Noun/Verb Analysis)

| Нэр үг → Класс | Үйл үг → Үйлдэл |
|---|---|
| Агуулах → `Warehouse` | Орлогот хүлээн авах → `receiveGoods()` |
| Нярав → `Storekeeper` | Зарлагаар гаргах → `issueGoods()` |
| Бараа → `Product` | Тайлан харах → `viewStockReport()` |
| Орлогын падаан → `ReceiptDocument` | Тооллого хийх → `doStockCount()` |
| Зарлагын падаан → `IssueDocument` | Падаан хэвлэх → `print()` |
| Падааны мөр → `DocumentLine` | Үлдэгдэл шинэчлэх → `process()` |
| Тооллого → `StockCount` | | |
| Нөөцийн тайлан → `StockReport` | | |
| Няравын тайлан → `StorekeeperReport` | | |
| Хүн → `Person` | | |
