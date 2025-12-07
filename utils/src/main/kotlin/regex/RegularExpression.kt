package regex

sealed interface RegularExpression {
    // εを含むかどうか
    fun hasEpsilon(): Boolean
    // 正規表現の微分
    fun differentiate(char: Char): RegularExpression

    fun isMatch(text: String): Boolean {
        val result = text.fold(this) { acc, ch -> acc.differentiate(ch) }
        return result.hasEpsilon()
    }
}

// 空集合
data object Empty : RegularExpression {
    override fun hasEpsilon(): Boolean = false
    override fun differentiate(char: Char): RegularExpression = Empty
}

// 単一要素集合
data object Epsilon : RegularExpression {
    override fun hasEpsilon(): Boolean = true
    override fun differentiate(char: Char): RegularExpression = Empty
}

// 文字
data class Character(private val char: Char) : RegularExpression {
    override fun hasEpsilon(): Boolean = false
    override fun differentiate(char: Char): RegularExpression {
        return if (this.char == char) {
            Epsilon
        } else {
            Empty
        }
    }
}

// 連結
data class Concat(
    val left: RegularExpression,
    val right: RegularExpression,
) : RegularExpression {
    override fun hasEpsilon(): Boolean {
        return left.hasEpsilon() && right.hasEpsilon()
    }

    override fun differentiate(char: Char): RegularExpression {
        return if (left.hasEpsilon()) {
            Or(
                Concat(left.differentiate(char), right),
                right.differentiate(char)
            )
        } else {
            Concat(left.differentiate(char), right)
        }
    }
}

// 和
data class Or(
    val left: RegularExpression,
    val right: RegularExpression,
) : RegularExpression {
    override fun hasEpsilon(): Boolean {
        return left.hasEpsilon() || right.hasEpsilon()
    }

    override fun differentiate(char: Char): RegularExpression {
        return Or(
            left.differentiate(char),
            right.differentiate(char)
        )
    }
}

// クリーネ閉包
data class Star(private val regex: RegularExpression) : RegularExpression {
    override fun hasEpsilon(): Boolean = true

    override fun differentiate(char: Char): RegularExpression {
        return Concat(
            regex.differentiate(char),
            Star(regex),
        )
    }
}

// 任意文字
data object Dot : RegularExpression {
    override fun hasEpsilon(): Boolean = false
    override fun differentiate(char: Char): RegularExpression = Epsilon
}
