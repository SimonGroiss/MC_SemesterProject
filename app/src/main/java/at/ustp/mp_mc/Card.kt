package at.ustp.mp_mc
"bomboclaaaat"
data class Card(
    val name: String,
    val mana_cost : String?,
    val colors: List<String>,
    val keywords: List<String>,
    val oracle_text: String,
    val toughness: String,
    val power: String,
    //in api its called: normal
    val image_url: String
)




data class CollectedCard(
    val id: Int,
    val card: Card,
)