Simulacija parkiranja

Ovaj projekat predstavlja Java aplikaciju za simulaciju parkiranja u aktivnoj parking zoni, sa tarifiranjem po zonama i višenedeljnom simulacijom dolazaka vozila.
Sistem se sastoji od tarifiranih vozila, tarifnika, parking automata i aktivne parking zone. Tarifnik definiše cene po tarifnim zonama i obezbeđuje da se dohvate cene za zadatu zonu uz proveru validnosti. 
Parking automat poseduje jedinstven automatski generisan identifikator, koristi tarifnik za naplatu parkiranja i vodi evidenciju o ukupno naplaćenom iznosu.
Aktivna parking zona sadrži više parking automata, naziv zone i srednje vreme dolaska vozila. Zona može biti otvorena, zatvorena i uništena. Prilikom otvaranja zone, svim automatima se postavlja novi tarifnik.
Simulacija dolazaka realizovana je korišćenjem niti, uz kontrolu sinhronizacije i izbegavanje race condition-a. Sve greške su pokrivene izuzecima koji im odgovaraju.

Glavni program demonstrira rad sistema tako što kreira jednu aktivnu parking zonu, otvara je, ispisuje trenutno stanje, zatvara zonu, ponovo ispisuje stanje i na kraju uništava zonu.

Primer izlaza:

<img width="458" height="95" alt="image" src="https://github.com/user-attachments/assets/bade45f6-4398-462d-9a55-7d7fe2775a1b" />
