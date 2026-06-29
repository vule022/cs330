# CS330 ZZO3N2 - Upravljanje entitetima (Restorani)

Android aplikacija u Kotlinu (Jetpack Compose + Retrofit) za upravljanje
restoranima. Komunicira sa REST API-jem simuliranim preko JSON Servera.
Nadogradnja na N1 - dodate su **izmena (PUT)** i **brisanje (DELETE)**.

**Grupa entiteta:** broj_indeksa % 30 + 1 = 4507 % 30 + 1 = **8 → Restorani**
Atributi: `naziv`, `lokacija`, `tipKuhinje`

## Funkcionalnosti
- **Dodavanje** restorana (POST) preko forme
- **Prikaz** liste restorana (GET) u `LazyColumn`
- **Izmena** restorana (PUT) preko forme
- **Brisanje** restorana (DELETE) dugmetom u listi
- Navigacija izmedju ekrana (Compose Navigation)
- Material 3 komponente, stanje preko `ViewModel`-a

## Pokretanje JSON Servera
1. Instalirati json-server (potreban Node.js):
   ```
   npm install -g json-server
   ```
2. U folderu projekta pokrenuti server na portu 3000:
   ```
   json-server --watch db.json --port 3000 --host 0.0.0.0
   ```
3. Aplikacija koristi adresu `http://10.0.2.2:3000/` (localhost racunara
   gledano iz Android emulatora).

## Pokretanje aplikacije
- Otvoriti folder u Android Studiju i pokrenuti na emulatoru.
- Server mora biti upaljen pre pokretanja aplikacije.

## Endpoint-i (Retrofit interfejs)
| Metoda | Putanja          | Opis                |
|--------|------------------|---------------------|
| GET    | /restorani       | Lista svih          |
| POST   | /restorani       | Dodavanje novog     |
| PUT    | /restorani/{id}  | Izmena postojeceg   |
| DELETE | /restorani/{id}  | Brisanje            |
