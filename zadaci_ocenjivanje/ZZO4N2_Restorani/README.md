# CS330 ZZO4N2 - Upravljanje entitetima (Restorani)

Android aplikacija u Kotlinu (Jetpack Compose + Room baza podataka) za
upravljanje restoranima. Podaci se trajno cuvaju u lokalnoj Room bazi
(nije potreban server). Nadogradnja na N1 - dodate su **izmena** i **brisanje**.

**Grupa entiteta:** broj_indeksa % 30 + 1 = 4507 % 30 + 1 = **8 → Restorani**
Atributi: `naziv`, `lokacija`, `tipKuhinje`

## Funkcionalnosti
- **Dodavanje** restorana kroz Compose formu (cuva se u Room bazu)
- **Prikaz** liste restorana u `LazyColumn`
- **Izmena** postojeceg restorana kroz formu
- **Brisanje** restorana dugmetom u listi
- Navigacija izmedju ekrana (Compose Navigation)
- Material 3 komponente, stanje preko `ViewModel`-a i `StateFlow`-a

## Struktura (Room)
- `data/Restoran.kt` - `@Entity`
- `data/RestoranDao.kt` - `@Dao` (insert, select, update, delete)
- `data/AppDatabase.kt` - `@Database` (singleton)
- `ui/RestoranViewModel.kt` - `AndroidViewModel` + `StateFlow`

## Pokretanje
- Otvoriti folder u Android Studiju i pokrenuti na emulatoru.
- Nije potreban server - baza je lokalna. Promene ostaju sacuvane i posle
  gasenja aplikacije.
