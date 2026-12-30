package com.example.ai

import kotlin.math.*

data class MathSolution(
    val expression: String,
    val steps: List<String>,
    val finalAnswer: String,
    val isQuadratic: Boolean = false,
    val isLinear: Boolean = false,
)

/**
 * Pure Kotlin offline mathematical solver supporting:
 * - Arithmetic & scientific expressions (+, -, *, /, ^, %, sqrt, sin, cos, tan, log, ln, abs, parentheses)
 * - Percentages (e.g., "25% of 400")
 * - Linear equations in x (e.g., "2x + 5 = 15", "4x - 7 = 2x + 5", "3(x - 2) = 9")
 * - Quadratic equations in x (e.g., "2x^2 - 5x + 2 = 0", "x^2 - 9 = 0")
 */
object OfflineMathSolver {

    fun trySolve(rawPrompt: String): MathSolution? {
        val cleaned = normalizePrompt(rawPrompt)
        if (cleaned.isBlank()) return null

        // 1. Check percentage "P% of N"
        parsePercentageOf(cleaned)?.let { return it }

        // 2. Check equations containing "=" and variable x
        if (cleaned.contains("=") && cleaned.contains("x", ignoreCase = true)) {
            solveEquationInX(cleaned)?.let { return it }
        }

        // 3. Check pure numeric / scientific expression evaluation
        if (looksLikeMathExpression(cleaned)) {
            val expr = extractExpression(cleaned)
            if (expr != null) {
                evaluateNumeric(expr)?.let { value ->
                    val formatted = formatNumber(value)
                    return MathSolution(
                        expression = expr,
                        steps = listOf(
                            "Evaluate the mathematical expression step by step following order of operations (PEMDAS).",
                            "$expr = $formatted",
                        ),
                        finalAnswer = formatted,
                    )
                }
            }
        }

        return null
    }

    private fun normalizePrompt(raw: String): String {
        return raw
            .replace("×", "*")
            .replace("÷", "/")
            .replace("−", "-")
            .replace("–", "-")
            .replace("²", "^2")
            .replace("³", "^3")
            .replace("√", "sqrt")
            .replace(Regex("(?i)\\bsquare\\s+root\\s+of\\s+(\\d+(?:\\.\\d+)?)"), "sqrt($1)")
            .replace(Regex("(?i)(\\d+(?:\\.\\d+)?)\\s+x\\s+(\\d+(?:\\.\\d+)?)"), "$1 * $2")
            .replace(Regex("(?i)\\bmultiplied\\s+by\\b"), "*")
            .replace(Regex("(?i)\\btimes\\b"), "*")
            .replace(Regex("(?i)\\bdivided\\s+by\\b"), "/")
            .replace(Regex("(?i)\\bplus\\b"), "+")
            .replace(Regex("(?i)\\bminus\\b"), "-")
            .replace(Regex("(?i)\\bsquared\\b"), "^2")
            .replace(Regex("(?i)\\bcubed\\b"), "^3")
            .replace(Regex("(?i)\\bpercent\\s+of\\b"), "% of")
            .replace(Regex("(?i)\\bpi\\b"), PI.toString())
            .trim()
    }

    private fun parsePercentageOf(text: String): MathSolution? {
        val match = Regex("(?i)(\\d+(?:\\.\\d+)?)\\s*%\\s*of\\s*(\\d+(?:\\.\\d+)?)").find(text) ?: return null
        val pct = match.groupValues[1].toDoubleOrNull() ?: return null
        val base = match.groupValues[2].toDoubleOrNull() ?: return null
        val result = (pct / 100.0) * base
        return MathSolution(
            expression = "${formatNumber(pct)}% of ${formatNumber(base)}",
            steps = listOf(
                "Convert percentage to decimal: ${formatNumber(pct)}% = ${formatNumber(pct)} / 100 = ${formatNumber(pct / 100.0)}",
                "Multiply by the base value: ${formatNumber(pct / 100.0)} × ${formatNumber(base)} = ${formatNumber(result)}",
            ),
            finalAnswer = formatNumber(result),
        )
    }

    private fun solveEquationInX(raw: String): MathSolution? {
        // Extract equation fragment around "="
        val candidate = raw
            .replace(politePrefixRegex, "")
            .replace(Regex("(?i)^find\\s+x\\s*(?:in|for|from)?\\s*:?\\s*"), "")
            .replace(Regex("(?i)^what\\s+is\\s+x\\s*(?:in|if)?\\s*:?\\s*"), "")
            .replace(Regex("(?i)\\s*for\\s+x\\s*[?.!]*$"), "")
            .trim()
            .trimEnd('?', '.', '!')

        val parts = candidate.split("=")
        if (parts.size != 2) return null
        val lhsStr = parts[0].trim()
        val rhsStr = parts[1].trim()
        if (lhsStr.isBlank() || rhsStr.isBlank()) return null

        // Represent polynomial a*x^2 + b*x + c by evaluating (lhs - rhs) at 3 points or parsing terms
        val f0 = evalAtX(lhsStr, 0.0)?.minus(evalAtX(rhsStr, 0.0) ?: return null) ?: return null
        val f1 = evalAtX(lhsStr, 1.0)?.minus(evalAtX(rhsStr, 1.0) ?: return null) ?: return null
        val fMinus1 = evalAtX(lhsStr, -1.0)?.minus(evalAtX(rhsStr, -1.0) ?: return null) ?: return null
        val f2 = evalAtX(lhsStr, 2.0)?.minus(evalAtX(rhsStr, 2.0) ?: return null) ?: return null

        // Deduce coefficients of ax^2 + bx + c = 0
        val c = f0
        val a = (f1 + fMinus1 - 2.0 * c) / 2.0
        val b = (f1 - fMinus1) / 2.0

        // Verify expression is indeed at most quadratic by checking f(2)
        val expectedF2 = a * 4.0 + b * 2.0 + c
        if (abs(f2 - expectedF2) > 1e-6) return null

        val eps = 1e-9
        return if (abs(a) < eps) {
            // Linear equation: bx + c = 0
            if (abs(b) < eps) {
                if (abs(c) < eps) {
                    MathSolution(
                        expression = candidate,
                        steps = listOf("Both sides simplify to identical expressions (0 = 0)."),
                        finalAnswer = "Infinitely many solutions (all real x)",
                        isLinear = true,
                    )
                } else {
                    MathSolution(
                        expression = candidate,
                        steps = listOf("Simplifying leaves a contradiction (${formatNumber(c)} = 0)."),
                        finalAnswer = "No solution",
                        isLinear = true,
                    )
                }
            } else {
                val x = -c / b
                MathSolution(
                    expression = candidate,
                    steps = listOf(
                        "Move all terms to standard form bx + c = 0: ${formatLinearPoly(b, c)} = 0",
                        "Isolate the x term: ${formatNumber(b)}x = ${formatNumber(-c)}",
                        "Divide both sides by ${formatNumber(b)}: x = ${formatNumber(-c)} / ${formatNumber(b)} = ${formatNumber(x)}",
                    ),
                    finalAnswer = "x = ${formatNumber(x)}",
                    isLinear = true,
                )
            }
        } else {
            // Quadratic equation: ax^2 + bx + c = 0
            val disc = b * b - 4.0 * a * c
            val stdForm = formatQuadraticPoly(a, b, c) + " = 0"
            val steps = mutableListOf(
                "Write in standard quadratic form ax² + bx + c = 0: $stdForm",
                "Identify coefficients: a = ${formatNumber(a)}, b = ${formatNumber(b)}, c = ${formatNumber(c)}",
                "Compute discriminant Δ = b² - 4ac = (${formatNumber(b)})² - 4(${formatNumber(a)})(${formatNumber(c)}) = ${formatNumber(disc)}",
            )
            when {
                disc > eps -> {
                    val sqrtD = sqrt(disc)
                    val x1 = (-b + sqrtD) / (2.0 * a)
                    val x2 = (-b - sqrtD) / (2.0 * a)
                    steps.add("Apply quadratic formula x = (-b ± √Δ) / (2a) = (${formatNumber(-b)} ± ${formatNumber(sqrtD)}) / ${formatNumber(2.0 * a)}")
                    steps.add("Two distinct real roots: x₁ = ${formatNumber(x1)}, x₂ = ${formatNumber(x2)}")
                    MathSolution(
                        expression = candidate,
                        steps = steps,
                        finalAnswer = "x = ${formatNumber(x1)} or x = ${formatNumber(x2)}",
                        isQuadratic = true,
                    )
                }
                abs(disc) <= eps -> {
                    val x = -b / (2.0 * a)
                    steps.add("Since Δ = 0, there is one repeated real root: x = -b / (2a) = ${formatNumber(x)}")
                    MathSolution(
                        expression = candidate,
                        steps = steps,
                        finalAnswer = "x = ${formatNumber(x)}",
                        isQuadratic = true,
                    )
                }
                else -> {
                    val realPart = -b / (2.0 * a)
                    val imagPart = abs(sqrt(-disc) / (2.0 * a))
                    steps.add("Since Δ < 0, roots are complex conjugates: ${formatNumber(realPart)} ± ${formatNumber(imagPart)}i")
                    MathSolution(
                        expression = candidate,
                        steps = steps,
                        finalAnswer = "x = ${formatNumber(realPart)} ± ${formatNumber(imagPart)}i",
                        isQuadratic = true,
                    )
                }
            }
        }
    }

    private fun evalAtX(expr: String, xValue: Double): Double? {
        val inserted = insertImplicitMultiplication(expr)
            .replace(Regex("(?i)(?<![a-z])x(?![a-z])"), "(${xValue})")
        return evaluateNumeric(inserted)
    }

    private val politePrefixRegex = Regex(
        "(?i)^(?:(?:please|hi\\s+basirah|hey\\s+basirah|basirah|can\\s+you|could\\s+you|tell\\s+me|help\\s+me)\\s+)*(?:what\\s+is\\s+(?:the\\s+(?:value|answer|result)\\s+(?:of|to)\\s+)?|what's\\s+|calculate\\s+|compute\\s+|evaluate\\s+|solve\\s+|find\\s+):?\\s*",
    )

    private fun looksLikeMathExpression(text: String): Boolean {
        if (!text.any { it.isDigit() }) return false
        val stripped = text
            .replace(politePrefixRegex, "")
            .trim()
            .trimEnd('?', '.', '!')
        // Contains at least one arithmetic operator or math function
        return stripped.any { it in charArrayOf('+', '-', '*', '/', '^') } ||
            Regex("(?i)\\b(sqrt|sin|cos|tan|log|ln|abs)\\s*\\(").containsMatchIn(stripped)
    }

    private fun extractExpression(text: String): String? {
        val stripped = text
            .replace(politePrefixRegex, "")
            .trim()
            .trimEnd('?', '.', '!')
        return if (stripped.isBlank()) null else insertImplicitMultiplication(stripped)
    }

    private fun insertImplicitMultiplication(expr: String): String {
        var s = expr.replace(" ", "")
        // 2x -> 2*x, 2( -> 2*(, )x -> )*x, )( -> )*(, x( -> x*(
        s = s.replace(Regex("(\\d)(x|X|\\()"), "$1*$2")
        s = s.replace(Regex("(x|X)(\\()"), "$1*$2")
        s = s.replace(Regex("(\\))(\\d|x|X|\\()"), "$1*$2")
        return s
    }

    fun evaluateNumeric(expression: String): Double? {
        return try {
            val parser = ExprParser(expression)
            val result = parser.parseExpression()
            if (parser.pos == parser.input.length && result.isFinite()) result else null
        } catch (_: Exception) {
            null
        }
    }

    private class ExprParser(raw: String) {
        val input: String = raw.replace(" ", "")
        var pos: Int = 0

        fun parseExpression(): Double {
            var x = parseTerm()
            while (pos < input.length) {
                when (input[pos]) {
                    '+' -> { pos++; x += parseTerm() }
                    '-' -> { pos++; x -= parseTerm() }
                    else -> return x
                }
            }
            return x
        }

        private fun parseTerm(): Double {
            var x = parsePower()
            while (pos < input.length) {
                when (input[pos]) {
                    '*' -> { pos++; x *= parsePower() }
                    '/' -> {
                        pos++
                        val denom = parsePower()
                        if (abs(denom) < 1e-15) throw ArithmeticException("Division by zero")
                        x /= denom
                    }
                    else -> return x
                }
            }
            return x
        }

        private fun parsePower(): Double {
            var base = parseUnary()
            if (pos < input.length && input[pos] == '^') {
                pos++
                val exp = parsePower()
                base = base.pow(exp)
            }
            return base
        }

        private fun parseUnary(): Double {
            if (pos < input.length && input[pos] == '+') {
                pos++
                return parseUnary()
            }
            if (pos < input.length && input[pos] == '-') {
                pos++
                return -parseUnary()
            }
            return parsePrimary()
        }

        private fun parsePrimary(): Double {
            if (pos >= input.length) throw IllegalArgumentException("Unexpected end")
            if (input[pos] == '(') {
                pos++
                val inner = parseExpression()
                if (pos >= input.length || input[pos] != ')') throw IllegalArgumentException("Missing )")
                pos++
                return inner
            }

            // Function name
            if (input[pos].isLetter()) {
                val start = pos
                while (pos < input.length && input[pos].isLetter()) pos++
                val func = input.substring(start, pos).lowercase()
                if (pos < input.length && input[pos] == '(') {
                    pos++
                    val arg = parseExpression()
                    if (pos >= input.length || input[pos] != ')') throw IllegalArgumentException("Missing )")
                    pos++
                    return when (func) {
                        "sqrt" -> {
                            if (arg < 0) throw ArithmeticException("Negative sqrt")
                            sqrt(arg)
                        }
                        "sin" -> sin(Math.toRadians(arg))
                        "cos" -> cos(Math.toRadians(arg))
                        "tan" -> tan(Math.toRadians(arg))
                        "log" -> log10(arg)
                        "ln" -> ln(arg)
                        "abs" -> abs(arg)
                        else -> throw IllegalArgumentException("Unknown function: $func")
                    }
                }
                throw IllegalArgumentException("Unexpected symbol: $func")
            }

            // Number
            val start = pos
            while (pos < input.length && (input[pos].isDigit() || input[pos] == '.')) pos++
            if (start == pos) throw IllegalArgumentException("Expected number at $pos")
            return input.substring(start, pos).toDouble()
        }
    }

    private fun formatLinearPoly(b: Double, c: Double): String {
        val bPart = "${formatNumber(b)}x"
        val cPart = when {
            abs(c) < 1e-9 -> ""
            c > 0 -> " + ${formatNumber(c)}"
            else -> " - ${formatNumber(abs(c))}"
        }
        return bPart + cPart
    }

    private fun formatQuadraticPoly(a: Double, b: Double, c: Double): String {
        val sb = StringBuilder("${formatNumber(a)}x²")
        if (abs(b) >= 1e-9) {
            sb.append(if (b > 0) " + ${formatNumber(b)}x" else " - ${formatNumber(abs(b))}x")
        }
        if (abs(c) >= 1e-9) {
            sb.append(if (c > 0) " + ${formatNumber(c)}" else " - ${formatNumber(abs(c))}")
        }
        return sb.toString()
    }

    fun formatNumber(value: Double): String {
        val rounded = (value * 1_000_000.0).roundToLong() / 1_000_000.0
        val asLong = rounded.toLong()
        return if (abs(rounded - asLong.toDouble()) < 1e-7) {
            asLong.toString()
        } else {
            rounded.toString().trimEnd('0').trimEnd('.')
        }
    }
}
