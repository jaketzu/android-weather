## Mitä Retrofit tekee?

Retrofit on Squaren kehittämä kirjasto, joka hallitsee HTTP-pyyntöjä Android sovelluksissa. Retrofit tekee HTTP-pyynnöistä helppoja ja tyyppiturvallisia, jäsentää JSON-esineet automaattisesti, toimii Kotlin Coroutines -kirjaston kanssa ja on helposti laajennettava.

## Miten JSON muutetaan dataluokiksi?

Googlen kehittämä Gson kirjasto mahdollistaa JSON-vastauksen muuntamista Java/Kotlin objektiksi automaattisesti. Tätä varten pitää kuitenkin olla valmiiksi määritelty dataluokka, jossa on samannimiset kentät kuin JSON-objektissa.

## Miten coroutines toimii tässä?

Kotlinin Coroutines-kirjasto mahdollistaa asynkronisen ohjelmoinnin Androidissa kirjoittamalla synkronisen näköistä koodia. Tämä on tärkeää, koska Android verkkopyynnöt täytyy tehdä taustasäikeessä eikä pääsäikeessä. Tässä sovelluksessa käytetään coroutine-funktiota säädatan hakemiseen. Säädatan viewmodelissa on funktio datan hakemiseen, mikä käynnistää uuden coroutinen taustasäikeessä käyttäen "launch"-komentoa. Käyttäen viewmodelia ja stateflowia, saamme näytettyä datan UI:ssa, heti kun se on saatavilla. 

## Miten UI-tila toimii?

ViewModelista löytyy weatherState-stateflowmuuttuja, jonka arvo on haun tuloksen WeatherResponse. Lukemalla tämän UI:ssa asStateFlow kanssa, saamme käyttöömme automaattisesti päivittyvän käyttöliittymän.

## Miten API-key on tallennettu?

OpenWeatherMapin API-avain on tallennettu "local.properties"-tiedostoon, joka on .gitignore:ssa, jottei se latautuisi gittiin. Muokkaamalla build.gradle-tiedostoa, saamme käyttöön BuildConfig-tiedoston, jonne local.properties-tiedostossa määritelty API-avain tallentuu buildin yhteydessä, jonka kautta voimme käyttää API-avainta vakioarvona sovelluksessa. Retrofit lukee tämän vakion tehdessään kutsuja OpenWeatherMap API:lle.
