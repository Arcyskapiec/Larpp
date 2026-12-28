package pl.anoja.larpp.ui.global.database.request

import androidx.compose.runtime.MutableState
import androidx.compose.ui.util.fastForEach
import pl.anoja.larpp.ui.global.database.record.User //import jest, bo sobie testuję kod wklikując dane użytkownika
import kotlin.math.pow

// dzielnik między elementami Request w zapytaniu
const val REQUEST_DIVIDER: String = "&" //TODO omówić składnię zapytań - OBECNY TO PLACEHOLDER

//ID poszczególnych tabel zgodnych z back-endem
// TODO ustalić konkretne id tabel - WSZYSTKIE OBECNE TO PLACEHOLDER!!!
enum class Table(val id: Int){
    CHARACTER(1),
    DESCRIPTION(1),
    EVENT(1),
    GROUP(1),
    PICTURE(1),
    ROLE(1),
    USER(0)
}

// Statusy dla Request
private enum class Status{
    TO_SEND, //do wysłania w tym cyklu
    PENDING, //wysłane, oczekuje odpowiedzi
    FULFILLED //zaktualizowane, do usunięcia
}

private class Request<T>(
    val state_to_update: MutableState<T>, //zmienna, która zostanie zaktualizowana po pobraniu danych
    val query: String //TODO zapytanie, w nim id tabeli, id zapytania oraz argumenty zapytania - Nie wiem, czy powinien być to String, więc PLACEHOLDER
    ){
    var status: Status = Status.TO_SEND

    fun toStringForAggregation(): String {
        return query
    }

    fun update(value: T?) {
        if (value == null){
            status = Status.FULFILLED //Być może do zmiany na inny status, jeśli brak danych lub niewłaściwe. Na razie FULFILLED, żeby się usuwało
            return
        }
        state_to_update.value = value as T
        status = Status.FULFILLED
    }
}

// @====================================== Obsługa Request Lokalnie ================================ @
private val requests: MutableList<Request<*>> = mutableListOf<Request<*>>()

fun submitRequest(
    state_to_update: MutableState<*>, //zmienna do zaktualizowania

    // TODO co do chuja wafla tu powinno być?? Na którym etapie zapytanie się ma "kompilować"???
    table: Table, //PLACEHOLDER tablica, z której kod ma zaczerpnąć informacje, będzie konwertowana na konkretne id
    query_id: Int, //PLACEHOLDER zapytanie, które ma zostać wykonane na tablicy
    arguments: Any
) {

    // TODO napisać klauzulę warunkową do obsługi bazy ROOM
    //if (brak połączenia z internetem lub aktualne dane na urządzeniu w ROOM) {
    //  wyślij zapytanie do bazy ROOM
    //  return <- BARDZO WAŻNE, RESZTA FUNKCJI MA SIĘ NIE WYKONYWAĆ, JEŚLI NIE TRZEBA/NIE MOŻNA POBIERAĆ DANYCH Z SERWERA
    //}

    // Dodanie Request do listy
    val request = Request(
        state_to_update = state_to_update,
        query = table.id.toString() + query_id.toString() + arguments.toString() //PLACEHOLDER
    )
    addRequest(request)
}

private fun addRequest(request: Request<*>){
    requests.add(request)
}

private fun findRequestByState(state: MutableState<*>): Request<*>? {
    return requests.find { it.state_to_update == state }
}

private fun doesRequestForStateExist(state: MutableState<*>): Boolean{
    return findRequestByState(state) != null
}

private fun getRequestsWithStatus(status: Status): MutableList<Request<*>> {
    val requests_with_status: MutableList<Request<*>> = mutableListOf<Request<*>>()

    val requests: MutableList<Request<*>> = requests
    requests.fastForEach {
        if(it.status == status){
            requests_with_status.add(it)
        }
    }

    return requests_with_status
}

private fun removeRequests(requests_to_remove: MutableList<Request<*>>){
    for( request in requests_to_remove){
        requests.removeAt(requests.indexOf(request))
    }
}

private fun removeAllRequests(){
    removeRequests(requests.toMutableList())
}

// @====================================== Wysyłanie Request' ów =================================== @

fun sendRequests() {

    val requests_to_send: MutableList<Request<*>> = getRequestsWithStatus(Status.TO_SEND)
    val aggregated_requests: String = aggregateRequests(requests_to_send)

    requests_to_send.fastForEach { it.status = Status.PENDING }

    // TODO napisać funkcję wysyłającą zagregowane zapytanie i wyczekujące odpowiedzi
    val response = fetchResponse(aggregated_requests = aggregated_requests)

    parseResponse("XD") //PLACEHOLDER
}

// TODO ustalić składnię zapytania i napisać odpowiednią funkcję agregującą
private fun aggregateRequests(requests: MutableList<Request<*>>): String {
    var aggregated_requests: String = ""

    requests.fastForEach {
        aggregated_requests += it.toStringForAggregation()
        aggregated_requests += REQUEST_DIVIDER
    }

    return aggregated_requests
}

// @================================ Odbieranie Request' ów ======================================== @
//TODO
private fun fetchResponse(aggregated_requests: String): String {
    //PLACEHOLDER
    return ("XD")
}

//TODO dopasowuje dane w odpowiedzi do Request i wywołuje updateRequest dla każdej informacji
private fun parseResponse(response: String) {


    //PLACEHOLDER DO TESTOWANIA, NIE DOTYKAJ, BO CIEBIE PODOTYKAM
    val request: Request<User>? = requests.find { it.state_to_update.value is User && it.status == Status.PENDING } as Request<User>?
    if (request != null){
        updateRequests(mutableListOf(request), mutableListOf( User(id = 0, "placeholde@gmail.com", "Placeholderowski")))
    }
    // KONIEC PLACEHOLDER
}

private fun <T> updateRequests(requests_to_update: MutableList<Request<T>>, new_values: MutableList<T>){
    //TODO napisać linijkę pod spodem lepiej, bo jak boga kocham, jebnie prędzej czy później
    requests_to_update.zip(new_values).fastForEach { it.first.update(it.second) }

    removeRequests(getRequestsWithStatus(Status.FULFILLED))
}

// @=================== Obsługa ID o konkretnej ilości znaków (prawdopodobnie zbędne) ============== @

// TODO ustalić konkretne długości danych w zapytaniu oraz składnię, o ile w ogóle potrzebne
// Przechowuje informacje odnośnie do tego, na ile znaków długie są poszczególne fragmenty zapytania do back-endu
private enum class IdLength(val length: Int){
    PLACEHOLDER(2)
}

// Zwraca wartość o 1 większą. Jeżeli miałaby przekroczyć limit znaków, zwraca 0
private fun incrementIdOverflow(int: Int, id_length: IdLength): Int {
    // Porównuje podaną liczbę z wartością o 1 mniejszą od 10^ilość znaków.
    // Czyli, jeżeli ilość znaków wynosi 2, to liczbę będzie porównywać względem 99
    return if (int >= 10.0.pow(id_length.length).toInt() - 1){
        0
    } else {
        int + 1
    }
}

private fun idToString(id: Int, id_length: IdLength): String {
    var id: String = id.toString()

    while(id.length < id_length.length){
        id = "0$id"
    }

    return id
}