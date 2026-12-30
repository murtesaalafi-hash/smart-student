package com.example.data

import com.example.model.*

object BiologyGrade12Course {

    fun createCourse(): Course = Course(
        id = "course_g12_nat_bio",
        title = "Biology",
        subject = "Biology",
        levelBadge = "Grade 12 • Natural Sci",
        grade = GradeLevel.GRADE_12,
        description = "Complete 5-unit Grade 12 Natural Science Biology course: Micro-organisms, Ecology & Biodiversity, Molecular Genetics, Evolution & Human Origins, and Animal Behaviour.",
        instructor = "Ms. Rahel Alemu",
        durationText = "12h 15m",
        totalLessonsLabel = "5 Units • 30 Lessons",
        rating = 4.9,
        progressPercent = 0,
        isEnrolled = true,
        isFavorite = false,
        isDownloaded = true,
        theme = SubjectTheme.BIOLOGY,
        stream = AcademicStream.NATURAL_SCIENCE,
        curriculumOrder = 4,
        coverTag = "5 Units • DNA & Evolution",
        overviewSummary = "Covers every unit of Grade 12 Biology plus Extreme Series summaries: Bacteria & Viruses, Nutrient Cycles/Biomes/Ethiopian Endemics, Genetics & Protein Synthesis, Origin of Life & Evolution, and Innate/Learned/Social Behaviour.",
        lessons = listOf(
            CourseLesson(
                id = "g12bio_u1",
                number = 1,
                unitTitle = "Unit 1 • Micro-organisms",
                title = "Bacteria, Ecology of Microbes & Viruses (HIV)",
                subtitle = "1.1–1.3 Prokaryotes, Gram Stain, Nitrogen Roles, Bacteriophages & HIV",
                objectives = listOf(
                    "Compare the five micro-organism groups: Protozoa, Fungi, Algae, Bacteria, and Viruses",
                    "Distinguish Gram-positive (thick peptidoglycan, purple) from Gram-negative bacteria (pink)",
                    "Explain viral lytic vs. lysogenic cycles and HIV retroviral reverse transcription",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Gram+ vs HIV",
                lessonText = TextbookBookRepository.unitFullText("biology_g12", 1, "Bacteria, microbes, and viruses (HIV)."),
                formulas = TextbookBookRepository.unitFormulas(
                    "biology_g12",
                    1,
                    listOf(
                        "5 Groups: Protozoa (Euk) • Fungi (Chitin) • Algae (Chloroplast) • Bacteria (Prok) • Viruses (Acellular)",
                        "Bacterial Shapes: Cocci (sphere), Bacilli (rod), Spirilla/Vibrio (spiral/comma)",
                        "Retrovirus HIV: ssRNA —(Reverse Transcriptase)→ Viral DNA → Host CD4 Genome",
                    ),
                ),
                workedExamples = listOf(
                    "Penicillin blocks peptidoglycan cross-linking in bacterial cell walls without harming human cells (which lack peptidoglycan) or viruses (acellular).",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12bio_ex1",
                        question = "Why are antibiotics like penicillin completely ineffective against viral infections such as influenza or HIV?",
                        options = listOf(
                            "Viruses are acellular and lack peptidoglycan cell walls or metabolic ribosomes targeted by antibiotics",
                            "Viruses digest antibiotics inside mitochondria",
                            "Antibiotics only bind Gram-negative outer membranes",
                            "Viruses reproduce too slowly to absorb drugs",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Antibiotics target bacterial structures (peptidoglycan cell wall synthesis or 70S ribosomes), which viruses completely lack.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12bio_u2",
                number = 2,
                unitTitle = "Unit 2 • Ecology",
                title = "Cycling Matter, Succession, Biomes, Biodiversity & Populations",
                subtitle = "2.1–2.5 Carbon/Nitrogen/Phosphorus Cycles, Ethiopian Vertebrates & Growth",
                objectives = listOf(
                    "Trace carbon, nitrogen (Rhizobium, Nitrosomonas, Nitrobacter, Pseudomonas), and phosphorus cycles",
                    "Distinguish primary succession on bare rock from secondary succession on disturbed soil",
                    "Compare biomes, Ethiopian vertebrate endemics, and arithmetic vs. exponential/logistic growth",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "N₂ → NH₄⁺ → NO₃⁻",
                lessonText = TextbookBookRepository.unitFullText("biology_g12", 2, "Cycling matter, succession, biomes, biodiversity, and populations."),
                formulas = TextbookBookRepository.unitFormulas(
                    "biology_g12",
                    2,
                    listOf(
                        "Nitrification: NH₄⁺ —(Nitrosomonas)→ NO₂⁻ —(Nitrobacter)→ NO₃⁻",
                        "Ethiopian Endemics: Mammals 22/277 • Birds 27/861 • Amphibians 17/63 • Reptiles 3/78 • Fish 4/101",
                        "Population Growth: Arithmetic (+d per step) vs. Exponential (×r per step, J-curve) vs. Logistic (K limit, S-curve)",
                    ),
                ),
                workedExamples = listOf(
                    "Waterlogged anaerobic soils favor denitrifying Pseudomonas bacteria, converting nitrate NO₃⁻ back into N₂ gas and reducing soil fertility.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12bio_ex2",
                        question = "Which bacteria oxidize nitrite (NO₂⁻) into plant-absorbable nitrate (NO₃⁻) during aerobic nitrification?",
                        options = listOf("Nitrobacter", "Nitrosomonas", "Pseudomonas", "Lactobacillus"),
                        correctOptionIndex = 0,
                        answerExplanation = "Nitrosomonas converts ammonium to nitrite (NH₄⁺ → NO₂⁻), and Nitrobacter converts nitrite to nitrate (NO₂⁻ → NO₃⁻).",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12bio_u3",
                number = 3,
                unitTitle = "Unit 3 • Genetics",
                title = "Mendelian Crosses, DNA, Protein Synthesis & Mutations",
                subtitle = "3.1–3.4 Monohybrid/Dihybrid, Semi-Conservative Replication & Translation",
                objectives = listOf(
                    "Solve Mendelian monohybrid (3:1), dihybrid (9:3:3:1), incomplete dominance, and sex-linked crosses",
                    "Explain semi-conservative DNA replication (Meselson-Stahl, helicase, DNA polymerase)",
                    "Trace transcription (DNA → mRNA) and translation (codons → tRNA anticodons → polypeptide)",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "DNA → mRNA → Protein",
                lessonText = TextbookBookRepository.unitFullText("biology_g12", 3, "Mendelian crosses, DNA replication, transcription, translation, and mutations."),
                formulas = TextbookBookRepository.unitFormulas(
                    "biology_g12",
                    3,
                    listOf(
                        "Base Pairing: A = T (or U in RNA)   •   C ≡ G   •   Chargaff: %A = %T, %G = %C",
                        "Central Dogma: DNA —(Transcription)→ mRNA —(Translation)→ Polypeptide",
                        "F₂ Ratios: Monohybrid 3:1 (geno 1:2:1)   •   Dihybrid 9:3:3:1",
                    ),
                ),
                workedExamples = listOf(
                    "A DNA template triplet 3'-TAC-5' transcribes to mRNA start codon 5'-AUG-3', matching tRNA anticodon UAC carrying Methionine.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12bio_ex3",
                        question = "Which enzyme synthesizes a complementary mRNA strand from a DNA gene template during transcription?",
                        options = listOf("RNA polymerase", "DNA ligase", "Helicase", "Reverse transcriptase"),
                        correctOptionIndex = 0,
                        answerExplanation = "RNA polymerase binds the promoter region and joins ribonucleotides complementary to the DNA template strand.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12bio_u4",
                number = 4,
                unitTitle = "Unit 4 • Evolution",
                title = "Origin of Life, Darwin vs. Lamarck, Evidence & Human Evolution",
                subtitle = "4.1–4.5 Natural Selection, Speciation, Hardy–Weinberg & Australopithecines",
                objectives = listOf(
                    "Contrast abiogenesis, Panspermia, and Oparin-Haldane biochemical origin (Miller-Urey)",
                    "Compare Lamarck's acquired inheritance with Darwin's Natural Selection",
                    "Interpret homologous vs. analogous structures, fossils, and human fossil evolution in Ethiopia",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "p²+2pq+q² = 1",
                lessonText = TextbookBookRepository.unitFullText("biology_g12", 4, "Origin of life, natural selection, Hardy-Weinberg equilibrium, and human evolution."),
                formulas = TextbookBookRepository.unitFormulas(
                    "biology_g12",
                    4,
                    listOf(
                        "Hardy–Weinberg Equilibrium: p + q = 1   •   p² + 2pq + q² = 1",
                        "Homologous = Same ancestry, different function (Divergent); Analogous = Different ancestry, similar function (Convergent)",
                        "Hominin Sequence: Ardipithecus → Australopithecus afarensis → Homo habilis → H. erectus → H. sapiens",
                    ),
                ),
                workedExamples = listOf(
                    "If recessive phenotype frequency q² = 0.09, then q = 0.3, dominant allele frequency p = 0.7, and heterozygous carrier frequency 2pq = 2(0.7)(0.3) = 0.42 (42%).",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12bio_ex4",
                        question = "Bat wings and human arms share the same underlying pentadactyl bone layout adapted for different uses. They exemplify:",
                        options = listOf("Homologous structures (divergent evolution)", "Analogous structures", "Vestigial organs", "Sympatric mutations"),
                        correctOptionIndex = 0,
                        answerExplanation = "Shared ancestral anatomical plan modified for distinct functions defines homology and divergent evolution.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12bio_u5",
                number = 5,
                unitTitle = "Unit 5 • Behaviour",
                title = "Innate, Learned, Courtship & Social Honeybee Behaviour",
                subtitle = "5.1–5.4 Reflexes, Taxes/Kineses, Conditioning, Insight & Waggle Dance",
                objectives = listOf(
                    "Contrast genetically wired innate behaviour (reflexes, kinesis, taxis, fixed action patterns) with learned behaviour",
                    "Differentiate habituation, imprinting, classical (Pavlov), operant (Skinner), latent, and insight learning",
                    "Explain territoriality, courtship pheromones, and honeybee round/waggle dance communication",
                ),
                durationMinutes = 40,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Innate vs Learned",
                lessonText = TextbookBookRepository.unitFullText("biology_g12", 5, "Innate, learned, courtship, and social honeybee behaviour."),
                formulas = TextbookBookRepository.unitFormulas(
                    "biology_g12",
                    5,
                    listOf(
                        "Innate Behaviour: Reflex Arc • Kinesis (random speed) • Taxis (directional toward/away) • Instinct/FAP",
                        "Learned Behaviour: Habituation • Imprinting • Classical (Pavlov) • Operant (Skinner) • Latent • Insight",
                        "Honeybee Dances: Round (<50 m food)   •   Waggle (distance + angle relative to vertical/Sun)",
                    ),
                ),
                workedExamples = listOf(
                    "A honeybee dancing vertically straight UP inside a dark hive signals food located directly toward the Sun outside.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12bio_ex5",
                        question = "Which simple innate orientation behaviour moves an organism directly toward or away from a directional stimulus such as light or chemicals?",
                        options = listOf("Taxis", "Kinesis", "Habituation", "Operant conditioning"),
                        correctOptionIndex = 0,
                        answerExplanation = "Taxis is a directional movement toward (+) or away (−) from a stimulus, whereas kinesis alters random speed/turning rate.",
                    ),
                ),
            ),
        ),
        notes = TextbookBookRepository.buildVerbatimUnitNotes(
            slug = "biology_g12",
            coursePrefix = "g12bio",
            chapterLabelPrefix = "Grade 12 Biology",
            unitTitles = listOf(
                "Micro-organisms",
                "Ecology",
                "Genetics",
                "Evolution",
                "Behaviour",
            ),
        ) + listOf(
            NoteArticle(
                id = "note_g12bio_u1_u3",
                title = "Units 1–3: Micro-organisms, Ecology & Molecular Genetics",
                chapter = "Grade 12 Biology • Units 1–3",
                readTimeMinutes = 12,
                definition = "Bacteria, retroviruses, biogeochemical N/C/P cycles, Ethiopian endemic conservation, and DNA transcription/translation anchor the first three units of Grade 12 Biology.",
                formula = "Gram+ (Purple, Thick Wall) | Nitrification (Nitrosomonas → Nitrobacter) | DNA → mRNA → Protein",
                explanation = """
### Unit 1: Bacteria vs. Viruses
• Gram-positive retains crystal violet (purple) due to thick peptidoglycan; Gram-negative washes purple out and stains pink with safranin due to outer lipopolysaccharide membrane.
• Retrovirus HIV uses enzyme Reverse Transcriptase to make viral cDNA inside helper T-cells.

### Unit 2: Succession & Ethiopian Biodiversity
• Pioneer species in primary succession: Crustose lichens → Foliose lichens → Mosses → Ferns/Grasses → Shrubs → Climax forest.
• Ethiopia ranks globally high in endemic birds (27 species) and mammals (22 species, e.g., Walia ibex, Ethiopian wolf, Mountain nyala).

### Unit 3: Genetics & Gene Expression
[EXAM ALERT] DNA contains Thymine (T) and deoxyribose; mRNA contains Uracil (U) and ribose. Transcription runs inside the nucleus; Translation runs on ribosomes in the cytoplasm!
                """.trimIndent(),
                example = "Frameshift Check: Deleting or inserting 1 or 2 DNA bases shifts every downstream codon triplet, usually wrecking the entire protein; inserting 3 bases adds/removes just 1 amino acid.",
                keyTakeaways = listOf(
                    "Fungi have chitin walls; plants have cellulose walls; bacteria have peptidoglycan walls.",
                    "Phosphorus cycle lacks an atmospheric gas phase—weathering rocks and sediments drive it.",
                    "Stop codons UAA, UAG, UGA terminate translation without adding an amino acid.",
                ),
                isBookmarked = false,
                isRead = false,
            ),
            NoteArticle(
                id = "note_g12bio_u4_u5",
                title = "Units 4–5: Evolution, Hardy–Weinberg & Animal Behaviour",
                chapter = "Grade 12 Biology • Units 4–5",
                readTimeMinutes = 11,
                definition = "Evolutionary mechanisms, Hardy–Weinberg population genetics, Ethiopian fossil heritage, and innate vs. learned animal behaviours complete Grade 12 Biology.",
                formula = "p + q = 1 & p² + 2pq + q² = 1 | Adaptive Selection | Round (<50 m) vs. Waggle Dance",
                explanation = """
### Unit 4: Selection Modes & Hardy–Weinberg
• Stabilizing selection favors average phenotypes (birth weight); Directional shifts toward one extreme (peppered moth, antibiotic resistance); Disruptive favors both extremes.
• Five conditions for no evolution (Hardy–Weinberg): large population, random mating, no mutation, no migration (gene flow), and no natural selection.

### Unit 5: Conditioning & Social Bees
[COMPARISON] Pavlov's Classical Conditioning pairs an involuntary reflex with a neutral stimulus (bell → salivation), whereas Skinner's Operant Conditioning shapes voluntary behaviour via rewards or punishments.
                """.trimIndent(),
                example = "Ethiopian Fossils: Hadar (Afar) yielded 'Lucy' (A. afarensis, 3.2 MYA), and Herto Bouri (Middle Awash) yielded early Homo sapiens idaltu (~160,000 yrs).",
                keyTakeaways = listOf(
                    "Allopatric speciation begins with physical geographic isolation (rivers, rift valleys, mountains).",
                    "Habituation conserves energy by filtering out repeated non-threatening stimuli.",
                    "Waggle dance angle relative to vertical up inside the hive encodes azimuth relative to the Sun.",
                ),
            ),
        ) + ExtremeSeriesNotesNatural.biologyNotes.map { it.copy(isBookmarked = false, isRead = false) },
        flashcards = listOf(
            FlashcardItem("fc_g12bio_1", "Unit 1 • Microbiology", "How do Gram-positive and Gram-negative bacteria differ in staining and wall structure?", "Gram+ has a thick peptidoglycan layer staining purple; Gram− has thin peptidoglycan beneath an outer lipid membrane staining pink."),
            FlashcardItem("fc_g12bio_2", "Unit 2 • Ecology", "Which two bacterial genera convert ammonium into nitrate during nitrification?", "Nitrosomonas (NH₄⁺ → NO₂⁻) followed by Nitrobacter (NO₂⁻ → NO₃⁻)."),
            FlashcardItem("fc_g12bio_3", "Unit 3 • Genetics", "Contrast the roles of mRNA and tRNA in protein synthesis.", "mRNA carries the codon sequence from nuclear DNA to the ribosome; tRNA matches anticodons to codons and delivers the corresponding amino acid."),
            FlashcardItem("fc_g12bio_4", "Unit 4 • Evolution", "List the five Hardy–Weinberg assumptions required for constant allele frequencies.", "Large population size, random mating, no mutations, no gene flow (migration), and no natural selection."),
            FlashcardItem("fc_g12bio_5", "Unit 5 • Behaviour", "What two pieces of information does a honeybee's waggle dance communicate?", "Direction (angle from vertical matches angle from Sun) and distance (duration/vigour of waggle run)."),
        ),
        videos = listOf(
            VideoLesson("vid_g12bio_1", 1, "Units 1–3: Microbes, Nitrogen Cycle & DNA Protein Synthesis", "Visual breakdown of Gram staining, HIV replication, nitrification, and transcription/translation.", "16:50", "smart_g12bio_1", 0.0f, false),
            VideoLesson("vid_g12bio_2", 2, "Units 4–5: Hardy–Weinberg Genetics, Human Evolution & Behaviour", "ESSLCE solved genetics problems, Ethiopian fossil timeline, and Pavlov vs Skinner drills.", "15:40", "smart_g12bio_2", 0.0f, false),
        ),
    )
}
