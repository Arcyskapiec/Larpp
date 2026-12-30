# Larpp
Larp application

## cel
zebranie informacji larpowych w jednym miejscu oraz ujednolicenie kanałów komunikacyjnych dla zorganizowanych oddziałów larpowych oraz wydarzeń

## funkcje
- F01. zapisywanie i porządkowanie informacji o postaciach graczy oraz oddziałach (wyświetlanie oraz uzupełnianie wprowadzonych przez użytkowników informacji z różnym dostępem do wyświetlania tych informacji dla różnych postaci)
- F02. obsługa wydarzeń larpowych (tworzenie wydarzenia, obsługa formularzy zgłoszeniowych) 
- F03. wyszukiwarka wydarzeń, oddziałów oraz postaci 
- F04. zakładanie i obsługa konta oraz profili różnych postaci
- F05. wyświetlanie mapy i terminów wydarzeń

## sposób uruchamiania
### uruchamianie aplikacji mobilnej
> [!WARNING] 
> Podłączenie applikacji mobilnej do backend-u jest zakomentowane w ./ui/component/card/placeholderUser/, obecnie kombinujemy z request-ami z applikacji
1. Włączyć developer mode na android telefonie (najlepiej wyszukać w internecie)
2. W developer mode włączyć możliwość debagowania przez USB 
3. Otworzyć projekt  za pomocą android studio w folderze ./Larpp/android_app
4. Podłączyć telefon do komputera przez USB
5. Otworzyć terminal  (Alt + F2) i napisać poniższe komendy
    - Dla Windows-a
``` Console
        cd ..
        cd platform_tools
        .\adb reverse tcp:8080 tcp:8080
``` 
    - Dla Linux-a
``` Console 
        adb reverse tcp:8080 tcp:8080
```
6. Jeśli w "Available devices" nie pojawił się podłączony telefon, to zmień ustawienia na android telefonie na przesyłanie plików i skorzystaj z poniższej komendy
    - Dla Windows-a
``` Console
        .\adb kill-server
``` 
    - Dla Linux-a
```
        adb kill-server
```
7. Uruchom aplikacje za pomocą przycisku "Run" (Shift + 10)

### uruchamianie backend-u
1. Uruchamianie Master-a 
    1. Otwórz terminał na komputerze i przejdź do ./Larpp/backend/Master
        ``` console
            cd ./Larpp/backend/Master
        ```
    2. Uruchom master-a poniższą komendą
        ``` console
            ./gradlew run
        ```
2. Uruchamianie Mikroserwisu (Slave-a)
    1. Otwórz terminał na komputerze i przejdź do mikroserwisu
        ``` console
            cd ./Larpp/backend/Slaves/<NazwaMikroSerwisu>
        ```
    2. Uruchom mikroserwis poniższą komendą
        ``` console
            ./gradlew run
        ```

# autorzy
Adam Szyller, Oleksandr Vorobiov, Noivry Noire, Alicja Kopiejć, Julia Dudko
