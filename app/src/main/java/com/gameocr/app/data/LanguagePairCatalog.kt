package com.gameocr.app.data

/**
 * 语言对注册表：把「源语言 -> 目标语言」当成数据，而不是写死进界面或某个引擎。
 *
 * 定制版当前只开放 [JA_ZH]（日译中）。以后要加英译中，只做三件事：
 *  1. 把 [EN_ZH] 的 enabled 改成 true；
 *  2. 在翻译引擎侧声明支持 "en"（端侧 ML Kit 的英文模型本身就是内置的）；
 *  3. 界面的语言对选项从本注册表读取，不要另写死一份列表。
 *
 * 之所以保留 [EN_ZH] 这条占位而不是删掉，是为了让「接得上」这件事在代码里可见，
 * 而不是靠口头约定。
 */
enum class TranslationLanguagePair(
    val sourceLang: String,
    val targetLang: String,
    val enabled: Boolean,
    val displayName: String,
) {
    JA_ZH("ja", "zh-CN", true, "日译中"),
    EN_ZH("en", "zh-CN", false, "英译中"),
}

object LanguagePairCatalog {

    /** 当前构建对外提供的语言对。界面与预设都从这里取。 */
    val active: List<TranslationLanguagePair> =
        TranslationLanguagePair.entries.filter { it.enabled }

    /** 新建预设时使用的语言对。 */
    val default: TranslationLanguagePair
        get() = TranslationLanguagePair.JA_ZH

    fun find(sourceLang: String, targetLang: String): TranslationLanguagePair? =
        TranslationLanguagePair.entries.firstOrNull {
            it.sourceLang.equals(sourceLang, ignoreCase = true) &&
                it.targetLang.equals(targetLang, ignoreCase = true)
        }
}
