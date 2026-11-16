package mayckgomes.com.dateplan.presentation.components.ads

/**
 * IDs das unidades de anúncio. Por padrão usam o banner de teste do Google.
 * Os IDs reais são injetados pelo app (via local.properties -> BuildConfig) em [configure].
 */
object AdsId {

    private const val TEST_BANNER = "ca-app-pub-3940256099942544/6300978111"

    var date: String = TEST_BANNER
        private set
    var memories: String = TEST_BANNER
        private set
    var profile: String = TEST_BANNER
        private set
    var relationship: String = TEST_BANNER
        private set
    var home: String = TEST_BANNER
        private set

    fun configure(
        date: String,
        memories: String,
        profile: String,
        relationship: String,
        home: String,
    ) {
        this.date = date
        this.memories = memories
        this.profile = profile
        this.relationship = relationship
        this.home = home
    }

}
