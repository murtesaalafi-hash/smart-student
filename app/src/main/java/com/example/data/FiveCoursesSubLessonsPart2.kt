package com.example.data

import com.example.model.LessonExercise
import com.example.model.SubLesson

/**
 * Structured unit sub-lessons and practice quiz expansions for:
 * - Grade 12 Chemistry (6-unit Natural Science textbook)
 * - Grade 12 History (9-unit Social Science textbook + Official Handouts)
 */
object FiveCoursesSubLessonsPart2 {

    val chemistryGrade12: Map<String, UnitCurriculumSupplement> = mapOf(
        "g12ch_u1" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson(
                    id = "g12ch_u1_s1",
                    number = 1,
                    title = "1.1–1.3 Mixtures, Tyndall Colloids & Solution Energetics",
                    content = "Distinguishes true solutions (<1 nm particles), colloids (1–1000 nm showing Tyndall light scattering and Brownian motion), and coarse suspensions. Solution formation balances endothermic solute/solvent separation (ΔH_lattice) against exothermic hydration enthalpy (ΔH_hyd).",
                    keyPoints = listOf("Polar solvents dissolve ionic/polar solutes ('like dissolves like'); non-polar solvents dissolve fats/oils.", "Gas solubility falls on heating and rises under pressure (Henry's Law S = kP)."),
                    formulas = listOf("ΔH_soln = ΔH_lattice + ΔH_hydration", "Henry's Law: S_gas = k_H · P_gas"),
                    workedExamples = listOf("Ammonium nitrate feels cold dissolving in water because positive ΔH_lattice slightly outweighs ΔH_hydration (endothermic ΔH_soln > 0)."),
                ),
                SubLesson(
                    id = "g12ch_u1_s2",
                    number = 2,
                    title = "1.4 Concentration Units: M, m, N, ppm & Mole Fraction",
                    content = "Expresses composition via Molarity M = n/V(L_soln), Molality m = n/mass_solvent(kg), Normality N = M × equivalents, weight percent %w/w, parts per million ppm, and mole fraction χ.",
                    keyPoints = listOf("Molality m and mole fraction χ stay completely invariant when temperature changes.", "During dilution M₁V₁ = M₂V₂, total solute moles remain constant."),
                    formulas = listOf("M = n / V(L)", "m = n / m_solvent(kg)", "N = n_eq / V(L) = M × valence factor", "M₁V₁ = M₂V₂"),
                    workedExamples = listOf("2 M H₂SO₄ (diprotic, 2 eq/mol) has Normality N = 2 × 2 = 4 N."),
                ),
                SubLesson(
                    id = "g12ch_u1_s3",
                    number = 3,
                    title = "1.5–1.6 Raoult's Law & Colligative Properties",
                    content = "Vapor-pressure lowering (ΔP = χ_solute P°), boiling-point elevation (ΔTb = i Kb m), freezing-point depression (ΔTf = i Kf m), and osmotic pressure (Π = i M R T) depend purely on dissolved particle count measured by van 't Hoff factor i.",
                    keyPoints = listOf("Isotonic solutions exert equal osmotic pressure; hypertonic causes cell crenation, hypotonic causes hemolysis."),
                    formulas = listOf("ΔTb = i Kb m", "ΔTf = i Kf m", "Π = i M R T", "ΔP = χ_solute P°"),
                    workedExamples = listOf("0.2 m CaCl₂ (i ≈ 3) has effective particle molality 0.6 m, lowering water's freezing point by 0.6 × 1.86 = 1.12 °C."),
                ),
            ),
            extraExercises = listOf(
                LessonExercise("g12ch_ex1b", "Which concentration unit remains unaffected by temperature expansion of the solution?", listOf("Molality (m)", "Molarity (M)", "Normality (N)", "Percent weight-by-volume (%w/v)"), 0, "Molality divides solute moles by solvent mass (kg), neither of which varies with temperature."),
                LessonExercise("g12ch_ex1c", "What is the Normality of a 1.5 M H₃PO₄ solution assuming complete 3-proton neutralization?", listOf("4.5 N", "1.5 N", "0.5 N", "3.0 N"), 0, "H₃PO₄ supplies 3 equivalents of H⁺ per mole, so N = 1.5 × 3 = 4.5 N."),
            ),
        ),
        "ch_l2" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("ch_l2_s1", 1, "2.1 Arrhenius, Brønsted–Lowry & Lewis Theories", "Broadens acids from H⁺ producers (Arrhenius) → proton donors (Brønsted–Lowry conjugate pairs) → electron-pair acceptors (Lewis, e.g., BF₃, AlCl₃, transition metal ions).", listOf("Stronger acid always creates a weaker conjugate base (Ka · Kb = Kw = 10⁻¹⁴)."), listOf("HA + B ⇌ A⁻ + BH⁺", "Kw = [H⁺][OH⁻] = 1.0×10⁻¹⁴ (25 °C)"), listOf("NH₃ acts as a Brønsted base accepting H⁺ AND a Lewis base donating its nitrogen lone pair.")),
                SubLesson("ch_l2_s2", 2, "2.2–2.3 Weak Acid/Base Ionization & Buffer Equilibria", "Computes [H⁺] ≈ √(Ka C₀), percent ionization, common-ion suppression, and Henderson–Hasselbalch buffer pH resistant to small acid/base additions.", listOf("Buffer capacity peaks when pH ≈ pKa (equimolar weak acid & conjugate base)."), listOf("pH = −log[H⁺]", "pH + pOH = 14", "pH = pKa + log([A⁻]/[HA])"), listOf("0.1 M CH₃COOH (Ka = 1.8×10⁻⁵) gives [H⁺] = √(1.8×10⁻⁶) ≈ 1.34×10⁻³ M ⇒ pH ≈ 2.87.")),
                SubLesson("ch_l2_s3", 3, "2.4–2.5 Salt Hydrolysis, Indicators & Titration Curves", "Predicts salt solution pH from parent strength (NH₄Cl acidic < 7, CH₃COONa basic > 7, NaCl neutral = 7) and matches titration equivalence points with appropriate acid-base indicators.", listOf("Phenolphthalein (pH 8.2–10) detects weak-acid/strong-base endpoints cleanly."), listOf("N_a V_a = N_b V_b", "Half-equivalence point: pH = pKa"), listOf("Neutralizing 25 mL of 0.2 M HCl takes 50 mL of 0.1 M NaOH (equivalence pH = 7.0).")),
            ),
            extraExercises = listOf(
                LessonExercise("g12ch_ex2b", "Which aqueous salt solution produces an ACIDIC solution (pH < 7) due to cation hydrolysis?", listOf("NH₄Cl", "NaCl", "CH₃COONa", "K₂CO₃"), 0, "NH₄⁺ (conjugate acid of weak base NH₃) hydrolyzes water to release H₃O⁺, while Cl⁻ does not hydrolyze."),
                LessonExercise("g12ch_ex2c", "In an acetic acid / sodium acetate buffer (pKa = 4.76) where [CH₃COO⁻] = [CH₃COOH], what is the buffer pH?", listOf("4.76", "7.00", "2.38", "9.24"), 0, "pH = pKa + log(1) = 4.76 + 0 = 4.76."),
            ),
        ),
        "ch_l1" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("ch_l1_s1", 1, "3.1–3.3 First Law Thermochemistry & Hess's Law", "Applies internal energy ΔE = q + w, constant-pressure enthalpy ΔH, and Hess's Law summation of reaction steps or standard enthalpies of formation ΔH°f.", listOf("Standard elements in their reference state (O₂(g), C(graphite), N₂(g)) have ΔH°f = 0."), listOf("ΔH°_rxn = Σ n ΔH°f(products) − Σ m ΔH°f(reactants)"), listOf("Reversing a thermochemical equation flips the sign of ΔH.")),
                SubLesson("ch_l1_s2", 2, "3.4–3.5 Entropy ΔS, Second Law & Gibbs Free Energy ΔG", "Entropy ΔS rises when solids melt/vaporize or gas moles increase; ΔG = ΔH − TΔS determines thermodynamic spontaneity under constant T and P.", listOf("ΔG < 0 spontaneous forward; ΔG = 0 at equilibrium; ΔG > 0 non-spontaneous."), listOf("ΔG = ΔH − T ΔS", "ΔG° = −R T ln K"), listOf("Ice melting (ΔH > 0, ΔS > 0) turns spontaneous only above T = 273 K (0 °C).")),
                SubLesson("ch_l1_s3", 3, "3.6 Chemical Equilibrium Kc/Kp & Le Chatelier's Principle", "Formulates mass-action constants Kc & Kp = Kc(RT)^Δn (omitting pure solids/liquids) and predicts directional shifts under stress.", listOf("Raising temperature shifts endothermic direction; raising pressure shifts toward fewer gas moles."), listOf("Kp = Kc (RT)^Δn_gas", "Haber: N₂(g) + 3H₂(g) ⇌ 2NH₃(g) (Δn = −2)"), listOf("At Q < Kc, reaction shifts forward to form more products until equilibrium is restored.")),
            ),
            extraExercises = listOf(
                LessonExercise("g12ch_ex3b", "Under what combination of enthalpy (ΔH) and entropy (ΔS) is a reaction spontaneous at ALL Kelvin temperatures?", listOf("ΔH < 0 and ΔS > 0", "ΔH > 0 and ΔS < 0", "ΔH < 0 and ΔS < 0", "ΔH > 0 and ΔS > 0"), 0, "In ΔG = ΔH − TΔS, negative ΔH and positive ΔS guarantee ΔG < 0 at every T > 0."),
                LessonExercise("g12ch_ex3c", "For 2SO₂(g) + O₂(g) ⇌ 2SO₃(g) (ΔH < 0), which stress increases equilibrium yield of SO₃?", listOf("Increasing total pressure and lowering temperature", "Adding an inert helium gas at constant volume", "Raising temperature dramatically", "Removing SO₂ reactant"), 0, "Higher pressure favors 2 gas moles (SO₃) over 3 reactant gas moles; lower T favors exothermic forward synthesis."),
            ),
        ),
        "g12ch_u4" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g12ch_u4_s1", 1, "4.1 Redox Reactions & Acidic/Basic Balancing", "Assigns oxidation numbers and balances half-reactions separately for mass (H₂O, H⁺/OH⁻) and charge (electrons) before canceling e⁻.", listOf("Higher oxidation state gains electrons (oxidizing agent reduced); reducing agent loses electrons."), listOf("MnO₄⁻ + 8H⁺ + 5e⁻ → Mn²⁺ + 4H₂O"), listOf("In MnO₄⁻, Mn is +7; in Cr₂O₇²⁻, Cr is +6.")),
                SubLesson("g12ch_u4_s2", 2, "4.2 Galvanic Cells, E°cell & Nernst Equation", "Uses spontaneous E°cell = E°cathode − E°anode > 0 with salt bridges maintaining electrical neutrality; adjusts non-standard concentrations via Nernst.", listOf("More positive reduction potential = stronger oxidizing agent reduced at cathode."), listOf("E°cell = E°_red(cathode) − E°_red(anode)", "E = E° − (0.0592/n) log Q"), listOf("Dry cells (Leclanché), Lead-acid car batteries, and Hydrogen-Oxygen fuel cells power portable/EV tech.")),
                SubLesson("g12ch_u4_s3", 3, "4.3–4.4 Electrolysis & Quantitative Faraday's Laws", "Drives non-spontaneous reductions/oxidations (Downs NaCl, Hall-Héroult Al₂O₃, Cu electrorefining, Ag electroplating) and quantifies mass deposited by Q = It.", listOf("1 Faraday = 96,485 C deposits 1 gram-equivalent mass of element."), listOf("m = (M · I · t) / (n · 96485)"), listOf("96,485 C reduces 1 mol Ag⁺ (108 g), 0.5 mol Cu²⁺ (31.75 g), or 1/3 mol Al³⁺ (9.0 g).")),
            ),
            extraExercises = listOf(
                LessonExercise("g12ch_ex4b", "Given E°(Cu²⁺/Cu) = +0.34 V and E°(Zn²⁺/Zn) = −0.76 V, what is E°cell of the standard Daniell cell?", listOf("+1.10 V", "+0.42 V", "−1.10 V", "+0.76 V"), 0, "E°cell = E°_cathode − E°_anode = +0.34 − (−0.76) = +1.10 V."),
                LessonExercise("g12ch_ex4c", "Approximately what mass of silver (M = 108 g/mol, n = 1) deposits when 1 Faraday (96,485 C) passes through AgNO₃?", listOf("108 g", "54 g", "216 g", "1.08 g"), 0, "1 Faraday supplies exactly 1 mole of electrons, reducing 1 mole of Ag⁺ = 108 g."),
            ),
        ),
        "g12ch_u5" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g12ch_u5_s1", 1, "5.1 Biogeochemical C, N & P Cycles", "Traces photosynthesis/respiration Carbon exchange, bacterial Nitrogen fixation/nitrification/denitrification, and mineral Phosphorus rock weathering without gaseous phase.", listOf("Rhizobium bacteria fix atmospheric N₂ into NH₃/NO₃⁻ plant nutrients."), listOf("N₂ + 8H⁺ + 8e⁻ → 2NH₃ + H₂ (Nitrogenase)"), listOf("Excess nitrate/phosphate fertilizer runoff causes lake eutrophication and algal blooms.")),
                SubLesson("g12ch_u5_s2", 2, "5.2 Metallurgy: Concentration, Roasting/Calcination & Refining", "Extracts Na (Downs electrolysis), Ca, Sn, Pb, Zn, Cr (aluminothermic), and ultrapure Si (zone refining) using froth flotation, roasting, calcination, and reduction.", listOf("Roasting heats sulfides in air (releasing SO₂); calcination decomposes carbonates in limited/no air."), listOf("ZnCO₃ → ZnO + CO₂ (Calcination)", "2ZnS + 3O₂ → 2ZnO + 2SO₂ (Roasting)"), listOf("Ethiopia explores potash (Dallol/Afar), tantalite (Kenticha), gold, and soda ash resources.")),
                SubLesson("g12ch_u5_s3", 3, "5.2–5.3 Industrial Chemicals: NH₃, HNO₃, H₂SO₄, Na₂CO₃ & Fertilizers", "Details industrial reactors: Haber-Bosch (NH₃), Ostwald (HNO₃), Contact Process (H₂SO₄ via oleum), Solvay (Na₂CO₃), Chlor-Alkali, Pulp/Paper, Glass, Cement & DAP/Urea fertilizers.", listOf("Contact synthesis absorbs SO₃ in concentrated H₂SO₄ to make oleum H₂S₂O₇ cleanly."), listOf("N₂ + 3H₂ ⇌ 2NH₃ (Fe, 450°C, 200 atm)", "2SO₂ + O₂ ⇌ 2SO₃ (V₂O₅)"), listOf("Solvay process regenerates ammonia catalyst via Ca(OH)₂ + 2NH₄Cl → CaCl₂ + 2NH₃ + 2H₂O.")),
            ),
            extraExercises = listOf(
                LessonExercise("g12ch_ex5b", "Why is SO₃ dissolved in concentrated H₂SO₄ (forming oleum) rather than directly in water during the Contact Process?", listOf("Direct reaction with water creates a dense, corrosive sulfuric acid mist that is difficult to condense", "SO₃ is completely insoluble in pure water", "Oleum instantly neutralizes H₂SO₄", "Water destroys V₂O₅ at room temperature"), 0, "SO₃ + H₂O is violently exothermic and forms an unmanageable acid fog; oleum H₂S₂O₇ dilutes smoothly into pure H₂SO₄."),
                LessonExercise("g12ch_ex5c", "Which industrial chemical process uses a finely divided Iron catalyst at ~450 °C and 200 atm?", listOf("Haber-Bosch process (NH₃)", "Contact process (H₂SO₄)", "Ostwald process (HNO₃)", "Downs cell (Na metal)"), 0, "Haber synthesis fixes atmospheric N₂ with H₂ over iron promoter catalysts."),
            ),
        ),
        "g12ch_u6" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g12ch_u6_s1", 1, "6.1–6.2 Polymer Classification & Step vs. Chain Polymerization", "Distinguishes natural vs. synthetic polymers, linear/branched vs. cross-linked networks, thermoplastic vs. thermoset thermal behavior, and addition vs. condensation mechanisms.", listOf("Addition needs double/triple bonds (C=C) with 100% atom economy; condensation releases H₂O/HCl/NH₃."), listOf("n(CH₂=CH₂) → −(CH₂−CH₂)ₙ−"), listOf("Bakelite (phenol-formaldehyde) forms irreversible 3D cross-links that char instead of melting.")),
                SubLesson("g12ch_u6_s2", 2, "6.3 Major Synthetic Plastics, Fibers & Vulcanized Elastomers", "Covers HDPE/LDPE, PP, PVC (pipes/insulation), PTFE/Teflon (non-stick), Polystyrene, PMMA (Plexiglass), Polyamides (Nylon-6,6), Polyesters (PET/Dacron), and sulfur-vulcanized polyisoprene tires.", listOf("Plasticizers soften rigid PVC; vulcanization builds disulfide cross-links in rubber."), listOf("HDPE (Ziegler-Natta linear) vs. LDPE (free-radical branched)"), listOf("Teflon's strong C–F bonds confer extreme chemical inertness and high melting resistance.")),
                SubLesson("g12ch_u6_s3", 3, "6.4 Natural Biopolymers: Polysaccharides, Proteins & Nucleic Acids", "Compares α-glucose linkages in digestible starch/glycogen with β-(1,4)-glucose chains in structural cellulose, amino acid peptide bonds in proteins, and DNA nucleotide bases.", listOf("Humans digest α-linked starch easily but lack cellulase enzymes for β-linked cellulose."), listOf("Amino acid condensation → –CO–NH– peptide linkage + H₂O"), listOf("Cellulose forms rigid plant cell walls due to extensive linear hydrogen bonding.")),
            ),
            extraExercises = listOf(
                LessonExercise("g12ch_ex6b", "Which synthetic polymer is formed by CONDENSATION polymerization with elimination of water molecules?", listOf("Nylon-6,6 (and Dacron / PET)", "Polyethylene (PE)", "Polyvinyl chloride (PVC)", "Polytetrafluoroethylene (Teflon)"), 0, "Dicarboxylic acids + diamines/diols form polyamides (Nylon) and polyesters (PET) by releasing H₂O."),
                LessonExercise("g12ch_ex6c", "What element is heated with natural rubber (polyisoprene) during Goodyear's vulcanization process to improve elasticity and strength?", listOf("Sulfur (S)", "Chlorine (Cl)", "Sodium (Na)", "Phosphorus (P)"), 0, "Sulfur forms covalent –S–S– cross-links between polyisoprene chains."),
            ),
        ),
    )

    val historyGrade12: Map<String, UnitCurriculumSupplement> = mapOf(
        "hist12_l1" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("hist12_l1_s1", 1, "1.1–1.2 Industrial Capitalism: Smith, Marx & Mechanization", "Traces Europe's transition from Mercantilism to Industrial Capitalism (Britain 1750–1850), Watt's rotary steam engine (1783/84), Liverpool–Manchester Railway (1830), Adam Smith's laissez-faire, and Marx's surplus-value critique.", listOf("Factory urbanization birthed two primary classes: industrial bourgeoisie and wage proletariat."), listOf("Mercantilism (16th–17th c.) → Industrial Revolution (Britain 1750+)"), listOf("Overproduction crises in Europe accelerated capital export and New Imperialism after 1885.")),
                SubLesson("hist12_l1_s2", 2, "1.3–1.5 Nationalism: Unification of Italy & Germany", "Compares Count Cavour's 'unification from above' + Garibaldi's 1,000 Red Shirts ('from below') crowning Italy (1861/1870) with Bismarck's three Prussian wars (1864, 1866 Königgrätz, 1870–71 Franco-Prussian → Versailles Jan 1871).", listOf("Franco-Prussian defeat withdrew French guards from Rome, allowing Italy's final September 1870 completion."), listOf("Plombières (1858) → Kingdom of Italy (1861) → Rome (1870) | Bismarck Empire (Jan 1871)"), listOf("Henri Dunant founded the International Red Cross after witnessing the bloody 1859 Battle of Solferino.")),
                SubLesson("hist12_l1_s3", 3, "1.6–1.7 US Civil War & The Balkan Eastern Question", "Covers 1861 Confederate secession, Emancipation Proclamation (Jan 1863), 13th/14th/15th Reconstruction Amendments, 1878 Treaty of San Stefano vs. Berlin, Balkan Wars (1912–13), and Sarajevo June 28, 1914.", listOf("13th Amendment ended slavery; 14th guaranteed citizenship/equal protection; 15th protected voting rights."), listOf("San Stefano (Mar 1878) → Congress of Berlin (Jul 1878) → Balkan Wars (1912–13)"), listOf("Congress of Berlin split Greater Bulgaria and let Austria-Hungary administer Bosnia-Herzegovina.")),
            ),
            extraExercises = listOf(
                LessonExercise("hist12_ex1b", "Which statesman unified Germany through 'Blood and Iron' across the Danish (1864), Austro-Prussian (1866), and Franco-Prussian (1870–71) wars?", listOf("Otto von Bismarck", "Count Camillo di Cavour", "Giuseppe Garibaldi", "Napoleon III"), 0, "Prussian Minister-President Otto von Bismarck orchestrated all three wars, crowning the German Empire at Versailles in January 1871."),
                LessonExercise("hist12_ex1c", "Which U.S. Constitutional Amendment ratified during Reconstruction formally abolished slavery across the United States?", listOf("13th Amendment (1865)", "14th Amendment (1868)", "15th Amendment (1870)", "19th Amendment (1920)"), 0, "The 13th Amendment ended slavery, followed by the 14th (citizenship) and 15th (male suffrage)."),
            ),
        ),
        "hist12_l2" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("hist12_l2_s1", 1, "2.1 Legitimate Trade & Scramble Motives", "Explains Europe's post-1807 shift from Transatlantic Slave Trade to cash crops ('Legitimate Commerce': palm oil, cocoa, groundnuts, rubber) and industrial motives behind the 1880s Scramble for Africa.", listOf("Explorers, missionaries, and chartered companies (Royal Niger, BSAC) preceded formal state conquest."), listOf("Berlin Conference (Nov 1884 – Feb 1885): Art. 34 Notification & Art. 35 Effective Occupation"), listOf("King Leopold II turned Congo Free State into a brutal personal rubber extraction colony.")),
                SubLesson("hist12_l2_s2", 2, "2.2 African Armed Resistance Movements", "Profiles Mandinka Samori Toure (1881–98), Ashanti Queen Yaa Asantewaa (Golden Stool 1900), Egypt's Urabi Pasha (1882), Sudanese Mahdists (1881–98 Omdurman), Herero/Nama (SW Africa), and Tanzania's Maji-Maji (1905–07).", listOf("Colonial superiority in Maxim machine guns and disunity among African polities defeated most rebellions except Ethiopia at Adwa."), listOf("Samori (West Africa) • Mahdi (Sudan) • Maji-Maji (East Africa)"), listOf("Prophet Kinjikitile Ngwale inspired Maji-Maji unity against German forced cotton quotas.")),
                SubLesson("hist12_l2_s3", 3, "2.3 British Indirect Rule vs. French Direct Assimilation", "Compares Lord Lugard's Indirect Rule utilizing indigenous chiefs/Emirs with French Assimilation & Association policies, plus settler land dispossession in Kenya, Algeria, and South Africa.", listOf("Colonial infrastructure (railways/ports) ran strictly from interior mines/plantations to coastal export ports."), listOf("Indirect Rule (Britain) vs. Direct Rule/Assimilation (France)"), listOf("Senegal's Four Communes (Dakar, Gorée, Rufisque, Saint-Louis) were rare hubs of French Assimilation.")),
            ),
            extraExercises = listOf(
                LessonExercise("hist12_ex2b", "Which two Articles of the 1884–1885 Berlin Act forced European powers to establish actual local administration to validate African territorial claims?", listOf("Articles 34 & 35 (Notification & Effective Occupation)", "Articles 1 & 2 (Free Navigation of Nile)", "Treaty of Wuchale Art. 17", "14 Points Clause 5"), 0, "Berlin's Principles of Notification (Art. 34) and Effective Occupation (Art. 35) accelerated rapid interior conquest."),
                LessonExercise("hist12_ex2c", "Who formulated and applied British 'Indirect Rule' governance in Northern Nigeria?", listOf("Lord Frederick Lugard", "Cecil Rhodes", "Albert Sarraut", "Samori Toure"), 0, "Lugard governed Northern Nigeria cost-effectively through existing Hausa-Fulani Emirs."),
            ),
        ),
        "hist12_l3" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("hist12_l3_s1", 1, "3.1–3.2 Trade, Tewodros II & Yohannes IV (1855–1889)", "Examines 19th-century Jabarti/Afkala long-distance trade (salt amole, coffee, ivory), Tewodros II's centralization/Gafat foundry/Magdala (1868), and Yohannes IV's victories over Egypt at Gundet (1875) & Gura (1876) plus Dogali (1887) & Metemma (1889).", listOf("After Tewodros, Wagshum Gobeze ruled briefly as Tekle Giyorgis II until Yohannes IV triumphed at Assam (1871)."), listOf("Tewodros II (1855–1868) → Yohannes IV (1872–1889) → Menelik II (1889–1913)"), listOf("Ras Alula Engida crushed Italian forces at Dogali on January 26, 1887.")),
                SubLesson("hist12_l3_s2", 2, "3.3–3.4 Menelik II, Wuchale Dispute & Battle of Adwa (1896)", "Traces Menelik's southern incorporation, Addis Ababa's founding (1886), Article XVII discrepancy in the 1889 Treaty of Wuchale, Amba Alage/Mekelle, and Ethiopia's historic March 1, 1896 victory at Adwa leading to the Treaty of Addis Ababa.", listOf("Empress Taytu Betul played a decisive diplomatic and military role cutting off Mekelle's water supply."), listOf("Amharic Art. 17: optional vs. Italian Art. 17: mandatory protectorate → Adwa (Mar 1, 1896)"), listOf("Treaty of Addis Ababa (Oct 26, 1896) annulled Wuchale and forced Italy to recognize full Ethiopian independence.")),
                SubLesson("hist12_l3_s3", 3, "3.5–3.6 Early 1900s Modernization & 1936–1941 Resistance", "Covers Addis–Djibouti Railway, Bank of Abyssinia (1905), Menelik II School (1908), 1906 Tripartite Treaty, Lij Iyasu, Zewditu/Tafari dual rule, 1931 Constitution, 1934 Walwal incident, Yekatit 12 (Feb 1937), Patriots (Belay Zeleke, Abebe Aregay, Zerai Deres), and May 5, 1941 Liberation.", listOf("Gideon Force alongside Arbegnoch Patriots expelled Fascist occupation in May 1941."), listOf("Mai Chew (Mar 1936) → Graziani Yekatit 12 (1937) → Liberation (May 5, 1941)"), listOf("Ethiopia protested at the League of Nations after Walwal (Dec 1934) but faced weak sanctions.")),
            ),
            extraExercises = listOf(
                LessonExercise("hist12_ex3b", "Which Ethiopian leader negotiated the cutting off of Italian water supplies at Mekelle and championed rejecting Article XVII of the Treaty of Wuchale?", listOf("Empress Taytu Betul", "Ras Gobena Dache", "Negus Mikael", "Fitawrari Habte Giyorgis"), 0, "Empress Taytu firmly opposed Italian diplomatic manipulation and directed the siege cutting off water to Mekelle fort."),
                LessonExercise("hist12_ex3c", "On what exact date did Emperor Haile Selassie triumphantly re-enter Addis Ababa following Allied and Patriot victory over Fascist Italy?", listOf("May 5, 1941", "March 1, 1896", "February 19, 1937", "September 12, 1974"), 0, "Liberation Day marks May 5, 1941—five years to the day after Italian troops entered Addis Ababa in 1936."),
            ),
        ),
        "hist12_l4" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("hist12_l4_s1", 1, "4.1 World War I (1914–1918) & Treaty of Versailles", "Covers Triple Alliance vs. Triple Entente, trench stalemate (Marne, Verdun, Somme), 1917 Russian withdrawal & US entry, Nov 11, 1918 Armistice, and Versailles War Guilt Clause 231 & League of Nations.", listOf("Ottoman, German, Austro-Hungarian, and Russian Empires all collapsed at the end of WWI."), listOf("Sarajevo (Jun 1914) → Armistice (Nov 11, 1918) → Versailles (Jun 1919)"), listOf("US Senate refusal to ratify Versailles kept the United States outside the League of Nations.")),
                SubLesson("hist12_l4_s2", 2, "4.2–4.3 Russian Revolution (1917), Great Depression & Fascism", "Contrasts March (February) democratic revolution against Tsar Nicholas II with Lenin's November (October) Bolshevik takeover, Brest-Litovsk (1918), 1929 Wall Street Crash, Mussolini's 1922 March on Rome, and Hitler's Nazi dictatorship (1933).", listOf("Keynesian demand spending & FDR's New Deal countered Great Depression unemployment."), listOf("February 1917 (Provisional Govt) → October 1917 (Bolsheviks/USSR 1922)"), listOf("Appeasement reached its peak at the Sept 1938 Munich Conference surrendering Czechoslovakia's Sudetenland.")),
                SubLesson("hist12_l4_s3", 3, "4.4 World War II (1939–1945): Turning Points & Outcomes", "Follows Sept 1, 1939 Poland Blitzkrieg, Fall of France (1940), Operation Barbarossa (Jun 1941), Pearl Harbor (Dec 7, 1941), turning points at Midway/El Alamein/Stalingrad (1942–43), Normandy D-Day (Jun 6, 1944), and August 1945 Hiroshima/Nagasaki.", listOf("Yalta and Potsdam conferences shaped post-war United Nations and Cold War zones."), listOf("Sept 1939 → Dec 1941 Pearl Harbor → 1942–43 Turning Points → 1944 D-Day → Aug 1945"), listOf("Over 60 million died in WWII, including 6 million Jews systematically murdered in the Nazi Holocaust.")),
            ),
            extraExercises = listOf(
                LessonExercise("hist12_ex4b", "Which September 1938 agreement symbolized British and French 'appeasement' by handing Czechoslovakia's Sudetenland to Nazi Germany?", listOf("Munich Agreement", "Treaty of Versailles", "Molotov–Ribbentrop Pact", "Potsdam Agreement"), 0, "Chamberlain and Daladier conceded the Sudetenland to Hitler at Munich in September 1938."),
                LessonExercise("hist12_ex4c", "What surprise military attack on December 7, 1941 brought the United States directly into World War II?", listOf("Japan's attack on Pearl Harbor", "Germany's invasion of Poland", "Operation Barbarossa", "Invasion of Sicily"), 0, "Imperial Japan bombed the US Pacific Fleet at Pearl Harbor on December 7, 1941."),
            ),
        ),
        "hist12_l5" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("hist12_l5_s1", 1, "5.1–5.2 United Nations, NATO/Warsaw & Non-Aligned Movement", "Reviews 1945 UN Charter (6 organs including P5 Security Council veto), Truman Doctrine, Marshall Plan, Berlin Airlift (1948–49), NATO (1949) vs. Warsaw Pact (1955), and Bandung (1955) / Belgrade (1961) NAM.", listOf("Ethiopia joined both the UN as a founding member (1945) and the Non-Aligned Movement."), listOf("UN (1945) • Truman/Marshall (1947) • NATO (1949) vs. Warsaw (1955)"), listOf("Permanent UN Security Council members holding veto power are USA, UK, France, USSR/Russia, and China.")),
                SubLesson("hist12_l5_s2", 2, "5.3–5.5 Asia & Middle East: India, PRC, Korea, Vietnam & Arab-Israeli Wars", "Examines 1947 Indian independence/Pakistan partition, Mao's 1949 People's Republic of China, Korean War (1950–53, Ethiopia's Kagnew Battalions), Vietnam War (1954–75), and 1948/1956 Suez/1967 Six-Day/1973 Yom Kippur Middle East wars.", listOf("Ethiopian Kagnew troops fought under UN Command in Korea without a single prisoner taken."), listOf("38th Parallel (Korea) | 17th Parallel (Vietnam) | Camp David (1978)"), listOf("Nasser nationalized the Suez Canal in 1956, sparking Anglo-French-Israeli intervention.")),
                SubLesson("hist12_l5_s3", 3, "5.6–5.7 Détente, Gorbachev & Dissolution of the USSR (1991)", "Covers Cuban Missile Crisis (1962), 1970s SALT I/Helsinki Détente, Brezhnev stagnation, Gorbachev's 1985 *glasnost* & *perestroika*, 1989 fall of the Berlin Wall, and December 1991 USSR dissolution.", listOf("Ending Cold War superpower rivalry removed Soviet backing from regimes such as Ethiopia's Derg in 1991."), listOf("Glasnost (Openness) + Perestroika (Restructuring) → 1989 Wall Falls → Dec 1991 CIS"), listOf("SALT I (1972) capped strategic nuclear missile launchers between the US and USSR.")),
            ),
            extraExercises = listOf(
                LessonExercise("hist12_ex5b", "Which prestigious Ethiopian military unit served with distinction under United Nations command during the 1950–1953 Korean War?", listOf("Kagnew Battalion", "Gideon Force", "Red Shirts", "Tateq Militia"), 0, "Three successive Kagnew Battalions drawn from Ethiopia's Imperial Bodyguard served heroically in Korea."),
                LessonExercise("hist12_ex5c", "What did Mikhail Gorbachev's twin 1985 Soviet reforms 'glasnost' and 'perestroika' signify respectively?", listOf("Political openness/transparency and economic restructuring", "Military buildup and colonial expansion", "Isolationism and single-party censorship", "Collectivization and nuclear testing"), 0, "Glasnost relaxed political/press censorship while perestroika attempted economic restructuring."),
            ),
        ),
        "hist12_l6" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("hist12_l6_s1", 1, "6.1 Post-1941 British Agreements, Eritrea & US Alliance", "Examines 1942/1944 Anglo-Ethiopian treaties restoring sovereignty, UN Resolution 390 A (V) federating Eritrea (1952–1962), and the 1953 US Mutual Defense Pact leasing Kagnew Communications Station.", listOf("Britain transferred the Ogaden (1948) and Haud & Reserved Area (1954) back to Ethiopia."), listOf("Anglo-Ethiopian (1942/44) → UN Res 390 A (V) (1950) → US Kagnew Pact (1953)"), listOf("US partnership funded Imperial Highway Authority, Ethiopian Airlines growth, and military modernization.")),
                SubLesson("hist12_l6_s2", 2, "6.2–6.3 Agrarian Land Tenure, 1960 Coup & Popular Rebellions", "Contrasts northern *rist* with southern *qelad* tenancy, traces the 1955 Constitution, Dec 1960 Neway Coup, Woyane (1943), Bale (1963–70), Gojjam (1968), Mecha-Tulama (1963), ELF/EPLF, and university student 'Land to the Tiller' (1965).", listOf("Tilahun Gizaw's December 1969 assassination galvanized militant university student opposition."), listOf("Rist vs. Qelad | Woyane (1943) • Neway Coup (1960) • Bale (1963–70) • Gojjam (1968)"), listOf("Parliament's 1964 rejection of tenancy reform deepened rural poverty exposed by the 1972–74 Wollo famine.")),
                SubLesson("hist12_l6_s3", 3, "6.4–6.6 1974 Revolution, Derg Socialism, Wars & 1991 Fall", "Follows Jan–Sept 1974 strikes, PMAC deposition of Haile Selassie (Sept 12, 1974), Bloody Saturday (Nov 23), 1975 Land Reforms, Red vs. White Terror, 1977–78 Ogaden Kara Mara victory, 1984–85 famine/resettlement, Afabet/Enda Sellase defeats, and May 28, 1991 EPRDF victory.", listOf("March 1975 Rural Land Proclamation nationalized all farmland with a 10-hectare family cap."), listOf("Sept 12, 1974 (Deposition) → Mar 1975 (Land Reform) → Mar 5, 1978 (Kara Mara) → May 28, 1991 (Derg Falls)"), listOf("TPLF, EPDM, OPDO, and EDORM united into EPRDF to end the 17-year Derg regime in May 1991.")),
            ),
            extraExercises = listOf(
                LessonExercise("hist12_ex6b", "Who led the Bale Peasant Rebellion (1963–1970) against *qelad* land dispossession and heavy taxation before settling with Gen. Jagama Kello?", listOf("General Waqo Gutu (with Kahin Abdi)", "Blatta Haile Mariam Redda", "Mengistu Neway", "Hamid Idris Awate"), 0, "General Waqo Gutu led organized Bale armed resistance throughout 1963–1970."),
                LessonExercise("hist12_ex6c", "What maximum family landholding ceiling did the Derg's March 1975 Rural Land Proclamation set after abolishing landlordism?", listOf("10 hectares", "100 hectares", "1 gasha (40 hectares)", "2 hectares"), 0, "The historic March 4, 1975 proclamation nationalized rural land, ending tenancy and limiting family holdings to 10 hectares."),
            ),
        ),
        "hist12_l7" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("hist12_l7_s1", 1, "7.1–7.3 Decolonization Waves (1957–1994)", "Follows Ghana (1957), 'Africa Year' 1960 (17 states), Algerian Evian Accords (1962), Portuguese 1974–75 liberation (Mozambique, Angola, Guinea-Bissau), Zimbabwe (1980), and South Africa's 1994 democratic triumph over Apartheid.", listOf("Guinean leader Sékou Touré stood alone among French West Africa rejecting de Gaulle's 1958 Community."), listOf("Ghana (1957) → Africa Year (1960) → Zimbabwe (1980) → South Africa Democracy (1994)"), listOf("Nelson Mandela's ANC & MK plus Steve Biko's Black Consciousness dismantled Apartheid by 1994.")),
                SubLesson("hist12_l7_s2", 2, "7.4 Post-Independence Governance & Economic Challenges", "Analyzes mono-crop dependency, mounting external debt, Cold War proxy interference (Congo Crisis, Biafra 1967–70), and successive military coups alongside 1979 removal of dictators Amin, Bokassa, and Nguema.", listOf("Artificial colonial borders created ethnic tensions that military regimes often cited to justify coups."), listOf("Cold War Proxy Arenas: Congo • Angola • Horn of Africa"), listOf("Nigeria's 1967–70 Biafran Civil War tested national unity before oil-era federalism returned.")),
                SubLesson("hist12_l7_s3", 3, "7.5 Pan-Africanism, OAU (1963) & African Union (2002)", "Compares 1945 Manchester Congress pioneers (Nkrumah, Kenyatta), Casablanca vs. Monrovia 1961 blocs, Emperor Haile Selassie's May 25, 1963 OAU synthesis in Addis Ababa, and 1999 Sirte → July 2002 AU launch.", listOf("Casablanca demanded instant political federation; Monrovia backed gradual cooperation respecting sovereign borders."), listOf("OAU (May 25, 1963) → Sirte Declaration (1999) → African Union (July 2002)"), listOf("AU replaced OAU's rigid non-interference rule with Peace & Security Council intervention authority.")),
            ),
            extraExercises = listOf(
                LessonExercise("hist12_ex7b", "Which Sub-Saharan colony became the first to win independence under Kwame Nkrumah in March 1957?", listOf("Ghana (Gold Coast)", "Nigeria", "Kenya", "Algeria"), 0, "Led by Kwame Nkrumah's CPP, Gold Coast became independent Ghana on March 6, 1957."),
                LessonExercise("hist12_ex7c", "In what city and year did the African Union (AU) formally replace the OAU following the 1999 Sirte Declaration?", listOf("Durban, South Africa (July 2002)", "Accra, Ghana (1958)", "Lagos, Nigeria (1975)", "Cairo, Egypt (1964)"), 0, "Launched in Durban in July 2002 under the Lomé Constitutive Act with headquarters remaining in Addis Ababa."),
            ),
        ),
        "hist12_l8" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("hist12_l8_s1", 1, "8.1 Post-1991 Transition & 1995 FDRE Federalism", "Examines the June 1991 Addis Ababa National Conference Transitional Charter, 1993 Eritrean independence referendum, and August 1995 FDRE Constitution (Article 39 self-determination & multi-party elections).", listOf("Public/state ownership of land persisted under both the 1975 Derg law and the 1995 FDRE Constitution."), listOf("Charter (Jun 1991) → FDRE Constitution (Aug 1995) → Elections (1995–2015+)"), listOf("Initial 9 regional states later expanded peacefully via constitutional referenda for Sidama and South West Ethiopia.")),
                SubLesson("hist12_l8_s2", 2, "8.2–8.3 1998–2000 War & Economic Policies (ADLI / UEAP)", "Covers the May 1998–2000 Ethio-Eritrean War, December 2000 Algiers Peace Agreement, 2002 EEBC ruling, 2018 normalization, ADLI industrial strategy, and electrification expansions.", listOf("ADLI targeted smallholder agricultural productivity as the engine for agro-industrial takeoff."), listOf("Badme Trigger (1998) → Operation Sunset (1999) → Algiers Pact (2000) → 2018 Peace"), listOf("Market liberalization post-1991 lifted the Derg's 500,000-Birr private investment cap.")),
                SubLesson("hist12_l8_s3", 3, "8.4 Abbay (Nile) Hydro-Politics, GERD & UN Peacekeeping", "Contrasts inequitable 1929 and 1959 Nile treaties (Egypt 55.5 BCM, Sudan 18.5 BCM, Ethiopia 0 BCM despite ~86% flow) with the citizen-funded 2011 GERD project and Ethiopian UN/AU peacekeeping.", listOf("Ethiopia contributed blue-helmet and AU peacekeepers across Rwanda, Liberia, Darfur, Abyei, South Sudan, and Somalia."), listOf("1959 Allocation: Egypt 55.5 + Sudan 18.5 + Ethiopia 0 BCM → GERD (2011)"), listOf("Citizen bonds and domestic financing built the 6,000+ MW GERD for regional clean energy sharing.")),
            ),
            extraExercises = listOf(
                LessonExercise("hist12_ex8b", "Which December 2000 peace treaty formally ended the 1998–2000 Ethio-Eritrean border war and established UNMEE?", listOf("Algiers Agreement", "Camp David Accord", "Treaty of Addis Ababa", "Lusaka Protocol"), 0, "Signed on December 12, 2000 in Algeria, establishing the Boundary Commission (EEBC) and UNMEE."),
                LessonExercise("hist12_ex8c", "What does the acronym ADLI stand for in post-1991 Ethiopian development strategy?", listOf("Agricultural Development-Led Industrialization", "African Democratic League Initiative", "Automated Domestic Land Integration", "Allied Defense Logistics Infrastructure"), 0, "ADLI prioritized agricultural productivity gains to generate raw materials and domestic markets for industry."),
            ),
        ),
        "hist12_l9" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("hist12_l9_s1", 1, "9.1 Ethiopian Indigenous Knowledge Features & Institutions", "Covers the 13 core attributes of Indigenous Knowledge alongside civic/ecological institutions: Oromo Gada, Sidama Luwa (5 rotational age grades), Afar Dagu communication network, and Konso dry-stone terracing.", listOf("Indigenous systems pass empirically tested democratic checks and soil conservation methods across generations."), listOf("Gada (Oromo) • Luwa (Sidama 8-yr grades) • Dagu (Afar) • Konso (400+ yr terraces)"), listOf("Konso's stone-walled terraces prevent soil erosion on steep arid hillsides across ~55 sq km.")),
                SubLesson("hist12_l9_s2", 2, "9.1 Arts, Manuscripts & Wollo Musical Scales (Kignit)", "Explores classical Ge'ez and Harari Arabic writings (*Hatata Zera Yacob*, 290-folio Khalili Quran), *Azmari* balladry, *Manzuma* poetry, Wollo's four musical modes (*kignit*), and Lalibela's recovered Afro-Aygeba Cross.", listOf("Wollo's four signature Ethiopian scales are Bati, Tizeta, Ambassel, and Anchihoye."), listOf("4 Kignit Modes: Bati • Tizeta • Ambassel • Anchihoye"), listOf("Afework Tekle, Gebrekristos Desta, and Skunder Boghossian pioneered modern Ethiopian fine art.")),
                SubLesson("hist12_l9_s3", 3, "9.2 UNESCO Tangible & Intangible Heritages of Ethiopia", "Catalogs monumental sites—Tiya (1980), Simien Mountains (1978), Harar Jugol (2006, 5 gates), Al-Nejashi Mosque (615 AD), Abba Jifar II Palace—and UNESCO living festivals (Meskel, Timket, Fichee-Chambalaalla, Irreecha).", listOf("Harar Jugol features a 16th-century wall, 5 historic gates, and 82 neighborhood mosques."), listOf("Tangible: Simien (1978), Tiya (1980), Harar (2006) | Intangible: Meskel, Timket, Fichee-Chambalaalla"), listOf("Sidama celebrates Fichee-Chambalaalla New Year sharing traditional *buurisame* prepared with enset and butter.")),
            ),
            extraExercises = listOf(
                LessonExercise("hist12_ex9b", "Which set lists ALL FOUR traditional Wollo Ethiopian musical scales (*kignit*)?", listOf("Bati, Tizeta, Ambassel, Anchihoye", "Gada, Luwa, Dagu, Kella", "Meskel, Timket, Irreecha, Gifaataa", "Alage, Gundet, Gura, Dogali"), 0, "Ethiopian classical pentatonic music centers on the four Wollo scales: Bati, Tizeta, Ambassel, and Anchihoye."),
                LessonExercise("hist12_ex9c", "What high-trust traditional oral communication network among the Afar people verifies and relays news rapidly across long distances?", listOf("Dagu", "Luwa", "Gada", "Halala Kella"), 0, "Dagu is Afar's cultural information-sharing ritual exchanging verified news along travel routes."),
            ),
        ),
    )

    fun supplementFor(lessonId: String): UnitCurriculumSupplement? =
        FiveCoursesSubLessonsPart1.physicsGrade10[lessonId]
            ?: FiveCoursesSubLessonsPart1.physicsGrade11[lessonId]
            ?: FiveCoursesSubLessonsPart1.physicsGrade12[lessonId]
            ?: chemistryGrade12[lessonId]
            ?: historyGrade12[lessonId]
}
