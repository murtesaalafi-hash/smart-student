package com.example.data

import com.example.model.NoteArticle
import com.example.model.NoteCategory

object ExtremeSeriesNotesNatural {

    val mathNotes: List<NoteArticle> = listOf(
        NoteArticle(
            id = "ext_nat_math_1",
            title = "Extreme Series: Limits, Continuity & L'Hôpital Shortcuts",
            chapter = "Extreme Series • Calculus & Analysis (Nat)",
            readTimeMinutes = 11,
            category = NoteCategory.EXTREME_SERIES,
            definition = "High-yield ESSLCE toolkit for evaluating 0/0 and ∞/∞ indeterminate limits, removable vs. jump discontinuities, horizontal/oblique asymptotes, and one-line derivative shortcuts.",
            formula = "lim(x→0) (sin ax)/(bx) = a/b   •   lim(x→∞) (1 + k/x)^(mx) = e^(km)   •   L'Hôpital (0/0): lim f(x)/g(x) = lim f'(x)/g'(x)",
            explanation = """
### Core Limit Patterns Tested Every Entrance Year
• Rational Infinity Trap: Compare highest degrees of numerator P(x) and denominator Q(x). If deg(P) < deg(Q) → 0; if deg(P) = deg(Q) → ratio of leading coefficients; if deg(P) = deg(Q) + 1 → divide polynomials for oblique asymptote y = mx + b.
• Absolute Value Left/Right Limits: lim(x→a⁺) |x − a|/(x − a) = +1 while lim(x→a⁻) |x − a|/(x − a) = −1, producing a classic jump discontinuity where the two-sided limit does not exist.
[FORMULA] Exponential Standard Form: lim(x→∞) ((x + a)/(x + b))^(cx) = e^((a − b)c). Rewrite immediately as ((x + b + (a − b))/(x + b))^(cx) to solve in 10 seconds.

### Continuity & Differentiability Hierarchy
• Differentiable ⇒ Continuous, but Continuous ⇏ Differentiable (sharp corners such as |x − 3| or vertical tangents x^(1/3) fail differentiability).
[EXAM ALERT] Never apply L'Hôpital's Rule unless direct substitution strictly yields 0/0 or ±∞/±∞. Applying it to a finite numerator/nonzero denominator is the #1 exam trap!
            """.trimIndent(),
            example = "Rapid Solve: Find lim(x→0) (1 − cos 4x) / x². Using 1 − cos θ ≈ θ²/2, numerator ≈ (4x)²/2 = 8x², so the limit equals 8 instantly (also confirmed by applying L'Hôpital twice: 16 cos 4x / 2 → 8).",
            keyTakeaways = listOf(
                "Memorize (1 − cos kx)/x² → k²/2 as x → 0 to bypass double differentiation.",
                "Always check left-hand vs. right-hand limits at piecewise split points and |u| absolute value boundaries.",
            ),
            isBookmarked = false,
        ),
        NoteArticle(
            id = "ext_nat_math_2",
            title = "Extreme Series: Integration, Conics & Vector Geometry",
            chapter = "Extreme Series • Calculus, Vectors & Conics (Nat)",
            readTimeMinutes = 12,
            category = NoteCategory.EXTREME_SERIES,
            definition = "High-frequency Grade 12 Natural Math problem blueprints covering definite integral properties, area between curves, eccentricity of conics, and 3D cross/dot products.",
            formula = "e = c/a (Ellipse: c² = a² − b², e < 1 | Hyperbola: c² = a² + b², e > 1)   •   u·v = |u||v|cosθ",
            explanation = """
### Integration & Optimization Traps
• Odd/Even Symmetry on [−a, a]: If f(−x) = −f(x) (odd), ∫[−a to a] f(x)dx = 0 immediately. If f(−x) = f(x) (even), double ∫[0 to a] f(x)dx.
• King's Property Shortcut: ∫[a to b] f(x)dx = ∫[a to b] f(a + b − x)dx—vital for fractional trig integrals like ∫[0 to π/2] sin(x)/(sin(x) + cos(x)) dx = π/4.
[FORMULA] Area Between Curves: Always integrate |(upper curve) − (lower curve)|; split integrals wherever curves intersect!

### Conics & Space Vectors Checklist
• Completing the Square Check: Ax² + Cy² + Dx + Ey + F = 0 represents an Ellipse if A·C > 0 (A ≠ C), Circle if A = C ≠ 0, Hyperbola if A·C < 0, and Parabola if either A = 0 or C = 0.
[COMPARISON] Dot Product (u·v = |u||v|cosθ → scalar; zero when orthogonal) vs. Cross Product (|u×v| = |u||v|sinθ → perpendicular vector giving parallelogram area; ½|u×v| = triangle area).
[EXAM ALERT] For a vertical ellipse, a² lies under y², NOT x². Always verify which denominator is larger before picking foci coordinates!
            """.trimIndent(),
            example = "Find the eccentricity of 9x² + 25y² = 225. Divide by 225 → x²/25 + y²/9 = 1. Here a = 5, b = 3, c = √(25 − 9) = 4, so e = c/a = 4/5 = 0.8.",
            keyTakeaways = listOf(
                "Test odd/even symmetry first on symmetric intervals [−a, a].",
                "In ellipses, a² is ALWAYS the larger denominator; c² = a² − b².",
            ),
        ),
    )

    val physicsNotes: List<NoteArticle> = listOf(
        NoteArticle(
            id = "ext_nat_phys_1",
            title = "Extreme Series: Momentum, Impulse, Rotational Dynamics & Optics",
            chapter = "Extreme Series • Mechanics, Momentum & Waves (Nat)",
            readTimeMinutes = 11,
            category = NoteCategory.EXTREME_SERIES,
            definition = "Condensed high-score guide bridging linear momentum & impulse (p = m·v, J = F·Δt = Δp) with rotational equivalents, moment-of-inertia rankings on inclines, Bernoulli pressure drops, and thin-lens/Doppler sign conventions.",
            formula = "p = m·v | J = F·Δt = Δp | I_hoop = MR² > I_cyl = ½MR² > I_sphere = (2/5)MR² | 1/f = 1/s + 1/s'",
            explanation = """
### Linear Momentum, Impulse & Rolling Angular Momentum
• Momentum & Impulse Essentials: Linear momentum p = m·v is conserved in isolated collisions (m₁v₁ᵢ + m₂v₂ᵢ = m₁v₁f + m₂v₂f); impulse J = F_avg·Δt = Δp equals the area under the Force–time graph.
• Down an Incline (Height h): Linear speed v = √(2gh / (1 + I/(MR²))). Therefore, objects with smaller shape factor k = I/(MR²) reach the bottom FIRST: solid sphere (2/5 = 0.4) beats solid cylinder (0.5), which beats hollow hoop (1.0).
• Parallel-Axis Theorem: I = I_cm + Md² shifts any centroid inertia to a parallel axis offset by distance d.
[EXAM ALERT] Conservation of L = Iω holds even when mass is dropped gently onto a spinning disk—mechanical kinetic energy decreases (inelastic rotational collision), while total angular momentum stays conserved!

### Thin Lens, Mirror & Doppler Sign Matrix
[FORMULA] Lens/Mirror Master Signs: Converging (convex lens / concave mirror) → f > 0; Diverging (concave lens / convex mirror) → f < 0; Real image (inverted, s' > 0); Virtual image (upright, s' < 0). Magnification m = −s'/s.
[COMPARISON] Doppler Shift: Moving TOWARD increases observed frequency (use '+' on numerator for observer, '−' on denominator for source); moving AWAY lowers observed frequency.
            """.trimIndent(),
            example = "A 2 kg puck stops in 0.4 s from 10 m/s: impulse J = Δp = −20 N·s and average force magnitude F = 20 / 0.4 = 50 N. Meanwhile, rolling down a ramp, a solid sphere (k = 2/5) beats a hollow ring (k = 1).",
            keyTakeaways = listOf(
                "Impulse J = F·Δt equals total change in momentum Δp = m(vf − vi).",
                "In rolling without slipping, static friction supplies torque without doing dissipative work.",
                "Virtual images formed by mirrors or thin lenses ALWAYS have s' < 0 and magnification m > 0 (upright).",
            ),
            isBookmarked = false,
        ),
        NoteArticle(
            id = "ext_nat_phys_2",
            title = "Extreme Series: Electromagnetism, AC Circuits & Modern Physics",
            chapter = "Extreme Series • Fields, Circuits & Quantum (Nat)",
            readTimeMinutes = 12,
            category = NoteCategory.EXTREME_SERIES,
            definition = "High-yield Grade 12 Physics synthesis covering Kirchhoff loop signs, RC/RLC impedance & resonance, Lorentz force paths, photoelectric threshold graphs, and nuclear decay.",
            formula = "Z = √(R² + (X_L − X_C)²)   •   f₀ = 1/(2π√(LC))   •   K_max = hf − φ₀   •   N(t) = N₀(½)^(t/T½)",
            explanation = """
### Magnetism & Induction Rules
• Charged Particle in Uniform B: Force F = qvB sinθ acts perpendicular to velocity, supplying centripetal acceleration with radius r = mv/(qB). Notice kinetic energy and speed remain UNCHANGED by a purely magnetic field!
• Induced EMF Trap: EMF ε = −N dΦ_B/dt is maximum when the plane of a rotating coil is PARALLEL to B (Φ_B = 0, rate of change peak), and zero when coil plane is perpendicular to B (Φ_B max, rate zero).
[EXAM ALERT] Step-up transformer increases voltage (V₂ > V₁) using N₂ > N₁, which simultaneously DECREASES secondary current (I₂ < I₁) so ideal power V₁I₁ = V₂I₂ holds!

### RLC Resonance & Photoelectric Graphs
[FORMULA] At AC Resonance (X_L = X_C): Impedance hits minimum Z = R, current peaks, phase angle φ = 0°, and power factor cos φ = 1.
• Photoelectric Effect Slope: Plotting K_max (vertical) vs. frequency f (horizontal) yields a straight line whose slope is ALWAYS Planck's constant h (independent of metal!), x-intercept is threshold f₀, and y-intercept is −φ₀ (negative work function). Doubling light intensity increases photocurrent ONLY—never K_max!
            """.trimIndent(),
            example = "In a series RLC circuit with R = 30 Ω, X_L = 80 Ω, and X_C = 40 Ω, total impedance Z = √(30² + (80 − 40)²) = √(900 + 1600) = 50 Ω, and phase angle tan φ = 40/30 ⇒ φ = 53.1° (current lags voltage).",
            keyTakeaways = listOf(
                "Magnetic forces do zero work on free charges (r = mv/qB).",
                "Slope of K_max vs. f graph equals h for every metal surface.",
            ),
        ),
    )

    val chemistryNotes: List<NoteArticle> = listOf(
        NoteArticle(
            id = "ext_nat_chem_1",
            title = "Extreme Series: Acid-Base Buffers, Kp/Kc & Electrochemistry",
            chapter = "Extreme Series • Physical Chemistry (Nat)",
            readTimeMinutes = 11,
            category = NoteCategory.EXTREME_SERIES,
            definition = "Essential quantitative problem patterns for pH/buffer neutralization, Kp vs. Kc conversion, spontaneity (ΔG° vs. E°cell), and Faraday electrolysis stoichiometry.",
            formula = "Kp = Kc(RT)^(Δn)   •   pH = pKa + log([Base]/[Acid])   •   ΔG° = −nFE°cell   •   m = (M·I·t)/(n·F)",
            explanation = """
### Equilibrium & Thermodynamics
• Kp vs. Kc Sign Check: Δn = (moles of gaseous products) − (moles of gaseous reactants). Exclude solids (s) and pure liquids (l)! If Δn = 0, then Kp = Kc.
• Common Ion & Buffer Shortcuts: A buffer forms either by mixing a weak acid + its conjugate salt (HA/A⁻) OR by partially neutralizing excess weak acid with strong base. At half-equivalence point ([HA] = [A⁻]), pH = pKa instantly!
[EXAM ALERT] Adding an inert gas at CONSTANT VOLUME does NOT shift equilibrium because partial pressures and molarities of reacting gases stay unchanged!

### Electrochemistry & Electrolytic Cell Traps
[COMPARISON] Galvanic/Voltaic Cell (spontaneous ΔG° < 0, E°cell > 0; Anode is NEGATIVE/oxidation, Cathode is POSITIVE/reduction) vs. Electrolytic Cell (non-spontaneous E°cell < 0 driven by external battery; Anode is POSITIVE/oxidation, Cathode is NEGATIVE/reduction).
• Remember RED CAT & AN OX: Oxidation ALWAYS occurs at the Anode and Reduction ALWAYS occurs at the Cathode in BOTH cell types!
[FORMULA] Faraday Charge: 1 Faraday = 96,485 C/mol e⁻. For Cu²⁺ + 2e⁻ → Cu, n = 2; for Al³⁺ + 3e⁻ → Al, n = 3.
            """.trimIndent(),
            example = "How many grams of Cu (M = 63.5 g/mol) deposit when 2.0 A flows through CuSO₄(aq) for 965 s? Charge Q = 2 × 965 = 1930 C = 0.02 F. Since n = 2, moles Cu = 0.02/2 = 0.01 mol → mass = 0.635 g.",
            keyTakeaways = listOf(
                "Exclude pure solids and liquids from Kc, Kp, and Δn gas counts.",
                "At the half-equivalence point of a weak acid titration, pH = pKa.",
                "Anode = Oxidation and Cathode = Reduction ALWAYS holds for both Galvanic and Electrolytic cells.",
            ),
            isBookmarked = false,
        ),
        NoteArticle(
            id = "ext_nat_chem_2",
            title = "Extreme Series: Kinetics, Organic Isomers & Industrial Chemistry",
            chapter = "Extreme Series • Kinetics & Organic Reactions (Nat)",
            readTimeMinutes = 10,
            category = NoteCategory.EXTREME_SERIES,
            definition = "High-frequency Grade 12 Chemistry notes covering half-life rate laws, functional group tests, Markovnikov addition, and Ethiopian chemical industries.",
            formula = "Zero-order t½ = [A]₀/2k   •   First-order t½ = 0.693/k (constant!)   •   Second-order t½ = 1/(k[A]₀)",
            explanation = """
### Rate Law & Half-Life Diagnostics
• Identify Reaction Order from Units of k: Zero-order → M·s⁻¹; First-order → s⁻¹; Second-order → M⁻¹·s⁻¹; Overall nth order → M^(1−n)·s⁻¹.
• Instant First-Order Check: Only a first-order reaction has a constant half-life independent of initial concentration [A]₀.

### Organic Functional Tests & Polymer Synthesis
[EXAM ALERT] Diagnostic Tests: Bromine water (Br₂/CCl₄) decolorizes with alkenes/alkynes (not benzene!). Tollens' reagent ([Ag(NH₃)₂]⁺) gives a silver mirror with ALDEHYDES (RCHO), not ketones (RCOR'). Esterification (RCOOH + R'OH ⇌ RCOOR' + H₂O) uses concentrated H₂SO₄ as catalyst and dehydrating agent.
• Industrial Processes Checklist:
  - Haber Process (NH₃): N₂ + 3H₂ ⇌ 2NH₃ over Fe catalyst, ~450°C, 200 atm.
  - Contact Process (H₂SO₄): SO₂ + ½O₂ ⇌ SO₃ over V₂O₅ catalyst (450°C).
  - Ostwald Process (HNO₃): NH₃ oxidation over Pt/Rh catalyst.
  - Solvay Process (Na₂CO₃): Brine (NaCl) + NH₃ + CO₂.
[COMPARISON] Addition Polymerization (unsaturated alkene monomers like ethene → polyethylene, no small molecule lost) vs. Condensation Polymerization (bifunctional monomers like diamine + diacid → Nylon-6,6 + H₂O lost).
            """.trimIndent(),
            example = "In a kinetics table where doubling [A] quadruples rate (2² = 4) while doubling [B] leaves rate unchanged (2⁰ = 1), the rate law is Rate = k[A]² and overall order is 2.",
            keyTakeaways = listOf(
                "Units of rate constant k immediately reveal overall reaction order.",
                "Tollens' & Fehling's tests distinguish aldehydes (+) from ketones (−).",
                "Remember Haber (Fe), Contact (V₂O₅), and Ostwald (Pt/Rh) catalysts.",
            ),
        ),
    )

    val biologyNotes: List<NoteArticle> = listOf(
        NoteArticle(
            id = "ext_nat_bio_1",
            title = "Extreme Series: Cellular Respiration, Photosynthesis & Enzymes",
            chapter = "Extreme Series • Bioenergetics & Enzymes (Nat)",
            readTimeMinutes = 11,
            category = NoteCategory.EXTREME_SERIES,
            definition = "Focused ESSLCE biology summary contrasting C3/C4/CAM carbon fixation, exact compartmental ATP/NADH outputs in respiration, and competitive vs. non-competitive enzyme inhibition.",
            formula = "Glycolysis (Cytosol): 2 ATP + 2 NADH   •   Krebs + ETC (Mitochondria): ~34–36 ATP   •   Total Aerobic ≈ 36–38 ATP",
            explanation = """
### Metabolic Compartments & Electron Carriers
• Aerobic Respiration Map:
  - Glycolysis (Cytosol, O₂ independent): 1 Glucose → 2 Pyruvate + 2 net ATP + 2 NADH.
  - Link Reaction & Krebs Cycle (Mitochondrial Matrix): Pyruvate → Acetyl-CoA (2 CO₂ + 2 NADH), followed by 2 turns of Krebs yielding 6 NADH, 2 FADH₂, 2 ATP (GTP), 4 CO₂.
  - Electron Transport Chain & Chemiosmosis (Inner Mitochondrial Membrane / Cristae): Final electron acceptor is O₂ (forming H₂O!). Without O₂, fermentation regenerates NAD⁺ in cytosol (lactic acid in muscles, ethanol + CO₂ in yeast).
[EXAM ALERT] Oxygen does NOT directly participate in glycolysis or the Krebs cycle—yet Krebs halts without O₂ because NADH/FADH₂ cannot unload electrons onto the ETC to regenerate NAD⁺/FAD!

### Photosynthesis: C3 vs. C4 vs. CAM Plants
[COMPARISON] C3 Plants (RuBisCO fixes CO₂ directly into 3-PGA in mesophyll; suffers photorespiration in hot dry air; wheat/teff/barley) vs. C4 Plants (PEP carboxylase fixes CO₂ into 4C oxaloacetate/malate in mesophyll, then pumps CO₂ to Calvin cycle inside Bundle Sheath cells [Kranz anatomy]; minimizes photorespiration; maize/sorghum/sugarcane) vs. CAM Plants (stomata open at NIGHT to store malic acid, close by DAY; cactus/pineapple).
• Enzyme Inhibition Curves: Competitive inhibitors mimic substrate at the active site (raises apparent Km; Vmax restored at high [S]). Non-competitive inhibitors bind an allosteric site (lowers Vmax permanently; Km stays unchanged).
            """.trimIndent(),
            example = "Exam Classic: Why do teff and sorghum differ on hot sunny afternoons? Sorghum (C4) avoids RuBisCO oxygenase wastage (photorespiration) using spatial Kranz separation, giving higher water-use efficiency.",
            keyTakeaways = listOf(
                "Final electron acceptor of mitochondrial ETC is O₂; final electron acceptor of linear light reactions is NADP⁺.",
                "Competitive inhibition is overcome by excess substrate (Vmax unchanged); non-competitive decreases Vmax.",
            ),
            isBookmarked = false,
        ),
        NoteArticle(
            id = "ext_nat_bio_2",
            title = "Extreme Series: Genetics, Evolution & Conservation Ecology",
            chapter = "Extreme Series • Genetics & Evolution (Nat)",
            readTimeMinutes = 11,
            category = NoteCategory.EXTREME_SERIES,
            definition = "Rapid-solve Grade 12 Biology playbook covering Hardy-Weinberg algebra, X-linked pedigrees, transcription/translation directionality, natural selection modes, and Ethiopian endemics.",
            formula = "p + q = 1   •   p² + 2pq + q² = 1   •   DNA 3'→5' template yields mRNA 5'→3' (A↔U, C↔G)",
            explanation = """
### Molecular Genetics & Pedigree Rapid Rules
• Transcription & Translation Traps: RNA polymerase reads the template DNA strand 3'→5' to synthesize mRNA 5'→3' (replacing Thymine T with Uracil U). Introns are spliced OUT and exons are joined BEFORE mature mRNA exits nuclear pores to ribosomes.
• Pedigree Identification Speed Test:
  - Autosomal Recessive: Unaffected parents can have an affected child; affects males & females equally.
  - X-Linked Recessive: Far more males affected; carrier mothers pass traits to ~50% of sons; affected father NEVER passes X-linked trait to his sons (passes Y!).
[FORMULA] Hardy-Weinberg Strategy: NEVER start with dominant phenotype (p² + 2pq). ALWAYS take √(recessive phenotype frequency q²) first to find q, then p = 1 − q, then heterozygote carriers = 2pq!

### Evolution Modes & Ethiopian Biodiversity
[COMPARISON] Directional Selection (shifts mean toward one extreme, e.g. antibiotic resistance) vs. Stabilizing Selection (narrows variation around middle, e.g. human birth weight) vs. Disruptive Selection (favors BOTH extremes, driving sympatric speciation).
• Endemic Wildlife Hotspots: Walia ibex (*Capra walie*) & Gelada baboon (Simien Mountains); Ethiopian wolf (*Canis simensis*) & Mountain nyala (*Tragelaphus buxtoni*) (Bale Mountains); Prince Ruspoli's turaco & Ethiopian bush-crow (southern savannas/jungles).
[EXAM ALERT] In Hardy-Weinberg problems, read carefully whether the question asks for allele frequency (q or p) vs. genotype/carrier percentage (2pq)!
            """.trimIndent(),
            example = "If 9% (0.09) of a population shows a recessive condition (q² = 0.09), then q = √0.09 = 0.3, p = 0.7, and heterozygous carriers = 2pq = 2(0.7)(0.3) = 0.42 = 42%.",
            keyTakeaways = listOf(
                "Always extract q = √(q²) from the homozygous recessive group first.",
                "Fathers pass X-linked alleles exclusively to daughters (100%) and Y chromosomes exclusively to sons.",
            ),
        ),
    )

    val englishNotes: List<NoteArticle> = listOf(
        NoteArticle(
            id = "ext_nat_eng_1",
            title = "Extreme Series: Conditionals, Inversion & Verb Precision",
            chapter = "Extreme Series • Entrance Grammar Tactics (Nat)",
            readTimeMinutes = 10,
            category = NoteCategory.EXTREME_SERIES,
            definition = "High-frequency Grade 12 ESSLCE English structural grammar patterns targeting inverted conditionals, subjunctive mood, subject-verb agreement traps, and participle clauses.",
            formula = "Type 3 Inversion: Had + S + V3, S + would have + V3   •   Negative Inversion: Never/Seldom + Aux + S + V",
            explanation = """
### Conditional & Subjunctive Patterns
• Four Standard Conditionals:
  - Zero (universal facts): If + Present, Present.
  - First (real future): If + Present, will/can + V1.
  - Second (unreal present/hypothetical): If + Past Simple (*were* for all subjects), would/could + V1.
  - Third (unreal past regret): If + Past Perfect (had + V3), would/could have + V3.
  - Mixed (past cause → present result): If + Past Perfect, would + V1 (now/today).
• Inverted Conditionals (Omit 'if'): *Should you need* help (Type 1); *Were I* in charge (Type 2); *Had they tested* the sample (Type 3).
[EXAM ALERT] Subjunctive Demand Verbs: Expressions like *insist, recommend, demand, suggest, essential that* take the BARE INFINITIVE in formal tests: "The committee insisted that the lab technician **submit** (NOT submits/submitted) the report."

### Subject-Verb Agreement Traps
[COMPARISON] Collective/Quantity Distractors: "The number of candidates **is** rising" (head = number → singular) vs. "A number of candidates **have** arrived" (idiom = several → plural). Ignore phrases in *with, as well as, along with, together with*—only *or / nor / not only...but also* match the NEARER subject!
            """.trimIndent(),
            example = "Spot the Correct Option: 'Not only the physics instructor nor the two assistants ____ present.'Wait: 'Not only... but also' matches the nearer subject ('two assistants' → WERE); in 'Neither the assistants nor the instructor ____ here,' match the nearer singular subject ('instructor' → IS).",
            keyTakeaways = listOf(
                "With 'along with / as well as / together with', match ONLY the first subject; with 'neither...nor / either...or', match the closer subject.",
                "Inverted 'Had + S + V3' ALWAYS takes 'would have + V3' (or 'would + V1 now' if mixed).",
            ),
            isBookmarked = false,
        ),
        NoteArticle(
            id = "ext_nat_eng_2",
            title = "Extreme Series: Reading Inference, Modals & Paragraph Cohesion",
            chapter = "Extreme Series • Comprehension & Writing (Nat)",
            readTimeMinutes = 10,
            category = NoteCategory.EXTREME_SERIES,
            definition = "Proven elimination tactics for ESSLCE reading passages, past-deduction modals, jumbled paragraph ordering, and academic dialogue completions.",
            formula = "Deduction: must have + V3 (~95% sure) | can't/couldn't have + V3 (impossible) | should have + V3 (unfulfilled duty)",
            explanation = """
### Past Modal Logic Matrix
• Certainty in Past Time: *must have + V3* ("The grass is soaked—it must have rained") vs. *can't/couldn't have + V3* ("She was in Hawassa all week—she can't have met him in Jimma").
• Regret vs. Unnecessary Action: *should have + V3* = ought to have done it, didn't; *needn't have + V3* = did it unnecessarily; *didn't need to + V1* = realized it wasn't needed and skipped it.
[EXAM ALERT] Don't confuse 'used to + V1' (discontinued past habit) with 'be/get used to + V-ing / noun' (accustomed to)!

### Jumbled Sentences, Dialogue & Reading Elimination
• Coherence Anchors for Jumbled Paragraphs: Step 1: Identify the general topic sentence (no orphan pronouns like *this, it, they, however*). Step 2: Pair definite-article nouns ("*The experiment*...") AFTER indefinite introductions ("*An experiment*..."). Step 3: Place transition adverbs (*Firstly → Furthermore → However → Consequently*) in strict logical sequence.
[COMPARISON] Tone Elimination in Reading MCQs: Watch for extreme absolutes (*always, never, solely, impossible*) unless directly stated; strong academic answers favor qualified evidence (*suggests, contributes to, illustrates*).
            """.trimIndent(),
            example = "Passage Inference Check: If paragraph 1 states 'Although copper wiring remains standard, superconducting cables cut resistive loss dramatically,' the author's primary purpose is to contrast an established limitation with a promising alternative.",
            keyTakeaways = listOf(
                "'Must have V3' expresses near-certain past deduction, NOT obligation ('had to V1').",
                "Track indefinite ('a/an') → definite ('the') nouns and pronouns to lock jumbled-paragraph order.",
            ),
        ),
    )
}
