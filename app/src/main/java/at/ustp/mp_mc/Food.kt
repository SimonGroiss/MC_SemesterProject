package at.ustp.mp_mc

/**
 * Tags for different kinds of diets
 */
enum class DietTag {
    PIG, BEEF, POULTRY, FISH, VEGETARIAN, VEGAN
}

/**
 * Description of a dish.
 */
data class Dish(
    /**
     * The dishes name.
     */
    val name : String,
    /**
     * Diet tags for this dish.
     */
    val tags: List<DietTag>,
    /**
     * Hint describing whether this dish has gluten.
     */
    val glutenHint: String
)
