package com.example.data

import com.example.model.NoteArticle
import com.example.model.NoteCategory

/**
 * Comprehensive Grade 12 Physics New Curriculum (Units 1–5) complete study guide notes
 * compiled directly from FDRE MoE Grade 12 Physics Unit 1–5 curriculum materials.
 */
object PhysicsGrade12NewCurriculumNotes {

    val unit1PhysicsAndSociety = NoteArticle(
        id = "note_g12ph_unit1_disciplines",
        title = "New Curriculum Unit 1: Physics and Human Society",
        chapter = "Grade 12 Physics • Unit 1 (New Curriculum)",
        readTimeMinutes = 16,
        category = NoteCategory.STUDY_GUIDE,
        definition = "Physics is the foundational natural science studying matter, energy, and their interactions; its principles underpin Chemistry, Biology, Astronomy, Geology, Engineering, Medical Diagnostics, Defence Systems, and Global Telecommunications.",
        formula = "Chemical Bonding (Quantum EM) | Fluid Hemodynamics & Neural Impulses (Biology) | Kepler/Newton Gravitation (Astronomy) | Optical Fiber TIR & EM Carriers (Comms)",
        explanation = """
### 1.1 Importance of Physics to Society
• Foundation of Understanding & Innovation: Physics decodes everyday mechanics (inertia, seatbelt impulse, balance) while driving macro-scale energy generation (hydroelectric dams, solar photovoltaics, wind turbines, thermonuclear fusion) and microelectronics.
• Economic & Environmental Impact: Physics advances agricultural irrigation hydraulics, remote satellite weather forecasting, sustainable power grids, and clean transport systems.

### 1.2 Physics Interactions with Other Sciences & Philosophy
• Physics & Chemistry: Atomic structure, orbital quantum numbers, valence electron sharing, ionic/covalent bonds, thermochemistry, and reaction spectroscopy are governed by electromagnetic and quantum mechanical laws.
• Physics & Biology (Biophysics):
  - Fluid mechanics describes blood pressure, Bernoulli flow, and vascular resistance.
  - Optics explains retinal focusing, compound microscopy, and laser eye surgery.
  - Bioelectricity governs sodium–potassium action potentials across neurons and electrocardiograms (ECG).
  - Biomechanics applies levers, torque, and stress/strain to human joints and bones.
• Physics & Astronomy (Astrophysics): Spectroscopy reveals stellar composition and Doppler redshift; Newtonian gravitation and Kepler's laws track planetary orbits, eclipses, and tidal locking.
• Physics & Geology (Geophysics): P-wave and S-wave seismic refraction maps Earth's mantle and core; gravimetric, magnetic, and electrical resistivity surveys locate groundwater, geothermal reservoirs, and mineral ores.
• Physics & Philosophy: Relativity and Quantum Mechanics revolutionized epistemology—challenging strict determinism with wave–particle duality, Heisenberg uncertainty, and spacetime curvature.

### 1.3 Physics & Engineering Disciplines
• Civil Engineering: Statics (ΣF = 0, Στ = 0), tensile/compressive stress, truss load distribution, and seismic damping.
• Mechanical Engineering: Thermodynamics (heat engines, refrigerators), kinematics, rotational torque, and turbine fluid flow.
• Electrical & Electronics Engineering: Ohm's law, Maxwell's electromagnetism, induction transformers, semiconductor junctions, and logic circuits.
• Chemical & Material Engineering: Heat exchangers, fluid transport pipes, reaction thermodynamics, and crystal lattice properties.

### 1.4 Medical Diagnostics, Defence & Communication Technologies
• Medical Physics:
  - X-Rays & CT Scans: High-energy photons penetrate soft tissue but absorb strongly in dense bone/calcium, forming shadow radiographs or 3D cross-sectional tomograms.
  - MRI (Magnetic Resonance Imaging): Strong superconducting magnets align hydrogen proton spins; RF pulses excite spin precession and measure relaxation times with zero ionizing radiation.
  - Ultrasound Imaging (Sonography): Piezoelectric transducers emit >20 kHz acoustic pulses and reconstruct internal organs/fetuses from acoustic impedance echoes.
  - Nuclear Therapy / PET: Controlled gamma isotopes image metabolic activity and ablate tumors.
• Defence Systems: Radar (RF microwave echo ranging & Doppler velocity tracking), sonar (underwater ultrasound), infrared night-vision goggles, ballistic missile kinematics, and laser rangefinders.
• Communication Systems: Fiber-optic cables transmit modulated laser pulses via Total Internal Reflection (θi > θc); geostationary and GPS satellites rely on relativistic clock corrections and microwave links.
        """.trimIndent(),
        example = "Hospital Choice Drill: A physician needs detailed soft-tissue imaging of a patient's brain without exposing the patient to ionizing radiation. MRI is chosen because it uses static B-fields and non-ionizing RF pulses rather than X-ray photons.",
        keyTakeaways = listOf(
            "MRI and Ultrasound use non-ionizing radiation (magnetic+RF and ultrasonic sound), whereas X-rays and CT scans use ionizing photons.",
            "Spectroscopy links physics to chemistry and astronomy by identifying atomic emission/absorption lines.",
            "Optical fibers rely on Total Internal Reflection (n_core > n_cladding) to carry high-bandwidth data with negligible loss.",
            "Geophysics uses seismic waves, gravity anomalies, and geomagnetic surveys to image Earth's interior.",
        ),
        isBookmarked = false,
        isRead = false,
    )

    val unit2TwoDimensionalMotion = NoteArticle(
        id = "note_g12ph_unit2_motion",
        title = "New Curriculum Unit 2: Two-Dimensional, Rotational & Planetary Motion",
        chapter = "Grade 12 Physics • Unit 2 (New Curriculum)",
        readTimeMinutes = 18,
        category = NoteCategory.STUDY_GUIDE,
        definition = "Two-dimensional motion decomposes projectiles into constant horizontal velocity and vertical free fall, connects circular centripetal acceleration with rigid-body rotational inertia and torque, and unifies orbital dynamics via Kepler's Three Laws and Newton's Universal Gravitation.",
        formula = "vx = u cosθ | vy = u sinθ − gt | H = u²sin²θ/(2g) | R = u²sin(2θ)/g | τ = Iα | L = Iω | T² = (4π²/GM) r³",
        explanation = """
### 2.1 Projectile Motion (Horizontal & Inclined Launches)
• Independence of Orthogonal Motions: Ignoring air resistance, horizontal acceleration ax = 0 (vx = u cosθ stays constant) while vertical acceleration ay = −g ≈ −9.8 m/s².
• Horizontal Launch from Height h: Time to hit ground t = √(2h / g); horizontal range R = uₓ · t = uₓ √(2h / g); impact speed v = √(uₓ² + (gt)²).
• Oblique Launch from Level Ground at Speed u, Angle θ:
  - Initial components: uₓ = u cosθ, uᵧ = u sinθ.
  - Time to Peak: t_up = (u sinθ) / g; Total Time of Flight: T = (2 u sinθ) / g.
  - Maximum Height: H = (u² sin²θ) / (2g).
  - Horizontal Range: R = (u² sin 2θ) / g. Maximum range on level ground occurs at θ = 45°; complementary angles (θ and 90° − θ, e.g., 30° and 60°) yield identical range R.
  - Trajectory Equation: y(x) = x tanθ − (g x²) / (2 u² cos²θ) (an inverted parabola).
[EXAM ALERT] At the maximum height of a projectile, vertical velocity vy = 0, but speed is NOT zero (v = u cosθ) and acceleration remains g downward!

### 2.2 Rotational Motion & Kinematics
• Angular Variables: Angular displacement θ (rad, 1 rev = 2π rad), angular velocity ω = Δθ/Δt (rad/s), angular acceleration α = Δω/Δt (rad/s²).
• Tangential Bridges (at radius r): Arc length s = rθ; tangential speed v_t = rω; tangential acceleration a_t = rα; centripetal acceleration a_c = v²/r = ω²r directed radially inward.
• Constant Angular Acceleration Equations:
  - ω = ω₀ + α t
  - θ = ω₀ t + ½ α t²
  - ω² = ω₀² + 2 α θ
  - θ = ½ (ω₀ + ω) t

### 2.3 Rotational Dynamics: Torque, Moment of Inertia & Angular Momentum
• Torque (Turning Effect of Force): τ = r F sinφ = r⊥ F (N·m).
• Moment of Inertia I: Rotational analog of mass: I = Σ mᵢ rᵢ².
  - Hoop / Thin Ring: I = M R²
  - Solid Cylinder / Uniform Disk: I = ½ M R²
  - Solid Sphere: I = 2/5 M R²
  - Thin Rod (about center): I = 1/12 M L²; (about one end): I = 1/3 M L².
• Newton's Second Law for Rotation: τ_net = I α.
• Rotational Kinetic Energy: K_rot = ½ I ω². Rolling without slipping combines translation and rotation: K_total = ½ M v² + ½ I ω².
• Angular Momentum L = I ω = r × p. Conservation of Angular Momentum: If net external torque τ_ext = 0, I₁ ω₁ = I₂ ω₂ (explaining why an ice skater spins faster when pulling arms inward).

### 2.4 Kepler's Laws & Newton's Universal Gravitation
• Kepler's First Law (Law of Orbits): Planets revolve around the Sun in elliptical orbits with the Sun at one focus.
• Kepler's Second Law (Law of Areas): The radius vector sweeps out equal areas in equal times (ΔA/Δt = constant)—a direct consequence of conservation of angular momentum L = m v r sinθ. Planets move fastest at perihelion (closest approach) and slowest at aphelion.
• Kepler's Third Law (Law of Periods): T² / r³ = (4π²) / (G M) = constant for all bodies orbiting central mass M.
• Newton's Universal Law of Gravitation: F = G m₁ m₂ / r² (G = 6.674×10⁻¹¹ N·m²/kg²).
• Gravitational Field Strength g(h) = G M / (R + h)², Orbital Speed v_orb = √(GM/r), Escape Speed v_esc = √(2GM/R) = √(2gR).
• Geostationary Satellites: Orbit directly above the equator with T = 24 hours (~35,786 km altitude), appearing stationary from Earth.
        """.trimIndent(),
        example = "Worked Rolling Race & Projectile Check: (1) A ball launched at 20 m/s at 37° (g = 10 m/s², sin37°=0.6, cos37°=0.8) stays airborne T = 2(20)(0.6)/10 = 2.4 s and lands R = 16 × 2.4 = 38.4 m away. (2) Rolling down the same incline, a solid sphere (I = 2/5 MR²) reaches the bottom first, ahead of a solid cylinder (1/2 MR²) and hoop (MR²).",
        keyTakeaways = listOf(
            "Horizontal projectile velocity u cosθ stays constant throughout flight while acceleration remains g downward.",
            "Complementary launch angles (e.g., 25° and 65°) produce equal horizontal range R on level terrain.",
            "When zero net external torque acts, angular momentum Iω is conserved.",
            "Kepler's 3rd Law links orbital period T and mean radius r: (T₁/T₂)² = (r₁/r₂)³.",
        ),
        isBookmarked = false,
        isRead = false,
    )

    val unit3FluidMechanics = NoteArticle(
        id = "note_g12ph_unit3_fluids",
        title = "New Curriculum Unit 3: Fluid Mechanics, Statics & Bernoulli's Principle",
        chapter = "Grade 12 Physics • Unit 3 (New Curriculum)",
        readTimeMinutes = 17,
        category = NoteCategory.STUDY_GUIDE,
        definition = "Fluid mechanics explains how liquids and gases transmit hydrostatic pressure, multiply force in hydraulic machines, generate Archimedes' buoyant upthrust, obey continuity of mass flow, and trade speed for static pressure under Bernoulli's energy theorem.",
        formula = "P = F/A | P = P₀ + ρgh | F₁/A₁ = F₂/A₂ | F_B = ρ_f V_sub g | A₁v₁ = A₂v₂ | P + ½ρv² + ρgh = const",
        explanation = """
### 3.1 Fluid Properties & Hydrostatic Pressure
• Phases & Density: Solids maintain fixed shape/volume; liquids have fixed volume and flow; gases expand to fill any container. Mass density ρ = m / V (kg/m³; ρ_water = 1000 kg/m³ = 1 g/cm³); Specific Gravity SG = ρ / ρ_water.
• Pressure in a Fluid at Rest: P = F⊥ / A (1 Pa = 1 N/m²; 1 atm = 101.3 kPa ≈ 760 mmHg).
• Hydrostatic Pressure Depth Law: P_abs = P₀ + ρ g h, where P₀ is surface/atmospheric pressure and ρ g h is gauge pressure. Pressure at equal depth in a connected stationary fluid is identical regardless of vessel shape ("hydrostatic paradox").
• Manometers & Mercury Barometers: An open U-tube manometer measures gauge pressure ΔP = ρ g Δh; Torricelli's mercury barometer supports ~0.76 m column at sea level.

### 3.2 Pascal's Principle & Hydraulic Systems
• Statement: Pressure applied to an enclosed, incompressible fluid is transmitted equally and undiminished to every point in the fluid and container walls.
• Hydraulic Multiplication:
  P₁ = P₂  ⇒  F₁ / A₁ = F₂ / A₂  ⇒  F₂ = F₁ (A₂ / A₁)
• Energy Conservation Check: While output force multiplies by A₂/A₁, output piston displacement shrinks proportionally: V = A₁ d₁ = A₂ d₂ ⇒ F₁ d₁ = F₂ d₂. Applied in car hydraulic lifts, excavators, and braking systems.

### 3.3 Archimedes' Principle & Buoyancy
• Statement: Any body wholly or partially submerged in a fluid experiences an upward buoyant force F_B equal to the weight of the fluid displaced:
  F_B = m_fluid g = ρ_fluid V_submerged g
• Apparent Weight: W_app = W_air − F_B.
• Floating & Sinking Conditions:
  - ρ_obj > ρ_fluid → sinks (net downward force).
  - ρ_obj = ρ_fluid → neutrally buoyant (suspended).
  - ρ_obj < ρ_fluid → floats with submerged fraction V_sub / V_total = ρ_obj / ρ_fluid.
  (Icebergs float with ~90% below sea water since ρ_ice/ρ_seawater ≈ 917/1025 ≈ 0.895.)

### 3.4 Fluid Dynamics: Continuity & Bernoulli's Equation
• Ideal Fluid Assumptions: Steady (laminar), incompressible, non-viscous (zero internal friction), and irrotational flow.
• Volume Flow Rate Q = V / t = A v (m³/s).
• Equation of Continuity (Conservation of Mass):
  A₁ v₁ = A₂ v₂
  Water speeds up smoothly when entering a narrow nozzle (smaller cross-section A₂ → higher speed v₂).
• Bernoulli's Equation (Conservation of Energy per Unit Volume):
  P₁ + ½ ρ v₁² + ρ g y₁ = P₂ + ½ ρ v₂² + ρ g y₂
  At constant elevation (y₁ = y₂), higher fluid speed lowers internal static pressure (explaining Venturi meters, airplane wing lift, atomizers/perfume sprayers, and storm roof lift-off).
• Torricelli's Law (Tank Hole Efflux): A pinhole at depth h below open surface ejects fluid at speed v = √(2 g h).

### 3.5 High-Pressure Systems & Industrial Safety
• High-pressure boilers, compressed gas cylinders, autoclaves, and deep hydraulic lines require pressure gauges, safety relief valves, burst discs, and periodic hydrostatic pressure inspection to guard against explosive rupture and cavitation.
        """.trimIndent(),
        example = "Hydraulic & Continuity Combined Example: (1) A hydraulic garage lift has A₁ = 10 cm² and A₂ = 500 cm². Pressing F₁ = 200 N lifts F₂ = 200 × (500/10) = 10,000 N. (2) Water flows at 2 m/s through a 4 cm² pipe into a 1 cm² nozzle: exit speed v₂ = 2 × (4/1) = 8 m/s.",
        keyTakeaways = listOf(
            "Gauge pressure ρgh depends ONLY on fluid density ρ, gravity g, and vertical depth h—not container width.",
            "Hydraulics multiply force (A₂/A₁) at the cost of moving the input piston a greater distance (d₁/d₂ = A₂/A₁).",
            "Floating fraction equals object density divided by fluid density (V_sub/V_tot = ρ_obj/ρ_fluid).",
            "Continuity demands higher flow speed in narrower pipes, where Bernoulli's theorem predicts lower static pressure.",
        ),
        isBookmarked = false,
        isRead = false,
    )

    val unit4Electromagnetism = NoteArticle(
        id = "note_g12ph_unit4_em",
        title = "New Curriculum Unit 4: Electromagnetism, Induction & Machines",
        chapter = "Grade 12 Physics • Unit 4 (New Curriculum)",
        readTimeMinutes = 18,
        category = NoteCategory.STUDY_GUIDE,
        definition = "Electromagnetism links moving charges and electric currents to magnetic fields (Oersted, Ampere, Lorentz force), explains how changing magnetic flux drives electromagnetic induction (Faraday's & Lenz's Laws), and powers motors, generators, transformers, MRI, and particle accelerators.",
        formula = "F = qvB sinθ | F = ILB sinθ | B_wire = μ₀I/(2πr) | Φ_B = BA cosθ | ε = −N ΔΦ_B/Δt | V_s/V_p = N_s/N_p = I_p/I_s",
        explanation = """
### 4.1 Magnetic Fields, Permanent Magnets & Electromagnets
• Magnetic Dipoles: Poles always exist in N–S pairs; exterior field lines emerge from North and enter South, never intersecting.
• Permanent Magnets vs. Electromagnets: Hard ferromagnetic alloys retain permanent alignment; solenoids with soft-iron cores create switchable, variable-strength B = μ₀ n I magnetic fields.
• Earth's Magnetic Field shields planets from solar wind particles and aligns compass needles along horizontal geomagnetic components.

### 4.2 Oersted's Discovery, Ampere's Law & Magnetic Forces
• Magnetic Field Around a Straight Wire: Right-Hand Grip Rule (thumb along conventional current I; curled fingers trace concentric circular B-field loops). Magnitude: B = (μ₀ I) / (2π r), where μ₀ = 4π×10⁻⁷ T·m/A.
• Force on Moving Charge (Lorentz Magnetic Force):
  F = q v B sinθ (direction via Right-Hand Palm/Cross-Product Rule for +q, reversed for −q).
  - Because F ⊥ v at every instant, magnetic force does ZERO work and cannot alter kinetic energy; uniform perpendicular B guides charges into circular cyclotron orbits of radius r = (m v) / (q B).
• Force on Current-Carrying Conductor: F = I L B sinθ.
• Force Between Parallel Wires: Wires carrying currents in the SAME direction attract; opposite directions repel: F/L = (μ₀ I₁ I₂) / (2π d).

### 4.3 Electromagnetic Induction: Faraday's & Lenz's Laws
• Magnetic Flux Φ_B = B A cosθ (Weber, 1 Wb = 1 T·m²), where θ is the angle between B and the loop area normal n̂.
• Faraday's Law of Electromagnetic Induction: Induced EMF equals the negative time rate of change of magnetic flux linkage:
  ε = −N (ΔΦ_B / Δt)
  Flux changes whenever magnetic field B, loop area A, or orientation angle θ changes.
• Lenz's Law: The polarity of induced EMF creates an induced current whose magnetic field opposes the flux change producing it—enforcing conservation of energy.
• Motional EMF across a moving straight conductor of length L gliding at v perpendicular to B: ε = B L v.

### 4.4 Transformers, Motors, Generators & Advanced Applications
• Transformers (AC Only): Two coils wound around a laminated soft-iron core (lamination cuts eddy-current heating).
  - Turns Ratio: V_s / V_p = N_s / N_p.
  - Ideal Power Conservation (P_p = P_s): V_p I_p = V_s I_s ⇒ I_s / I_p = N_p / N_s.
  - Step-up transformers (N_s > N_p) raise transmission line voltage to reduce current I and drastically cut I²R thermal losses.
[EXAM ALERT] Steady DC fed into a transformer primary induces ZERO secondary voltage after initial switch-on because ΔΦ_B/Δt = 0!
• Electric Generators vs. DC Motors:
  - Generator rotates a coil in a magnetic field to convert mechanical rotation into EMF ε(t) = N B A ω sin(ωt).
  - Electric Motor sends current into a coil inside B, producing magnetic torque τ = N I A B sinφ to drive rotation.
• Technological Applications & Safety: Electric bells (self-interrupting electromagnet), Magnetic Resonance Imaging (MRI), cyclotron/synchrotron particle accelerators, induction stoves, and EM safety shielding (avoiding high-voltage arcing, pacemaker interference near high-Tesla MRI fields, and grounding induction surges).
        """.trimIndent(),
        example = "Transformer Grid Efficiency Problem: A step-up transformer has 200 primary turns and 1,000 secondary turns connected to 240 V AC delivering 10 A primary current. Secondary voltage V_s = 240 × (1000/200) = 1,200 V, and secondary current I_s = 10 × (200/1000) = 2.0 A (P = 2,400 W).",
        keyTakeaways = listOf(
            "A uniform magnetic field never changes a charge's speed because magnetic force F = q(v × B) does zero work.",
            "Induced EMF requires CHANGING magnetic flux ΔΦ_B/Δt (varying B, A, or θ).",
            "Lenz's law opposes the change in flux (increasing flux triggers opposing induced B; decreasing flux triggers reinforcing B).",
            "Transformers operate on AC only and step voltage up while stepping current down proportionally.",
        ),
        isBookmarked = false,
        isRead = false,
    )

    val unit5BasicElectronics = NoteArticle(
        id = "note_g12ph_unit5_electronics",
        title = "New Curriculum Unit 5: Basic Electronics, Semiconductors & Logic Gates",
        chapter = "Grade 12 Physics • Unit 5 (New Curriculum)",
        readTimeMinutes = 17,
        category = NoteCategory.STUDY_GUIDE,
        definition = "Modern electronics controls electrical signals using doped silicon semiconductors, p-n junction diodes (rectifiers & LEDs), bipolar junction transistors (amplifiers & electronic switches), integrated circuits, and binary Boolean logic gates.",
        formula = "I_E = I_B + I_C | β = I_C / I_B | AND: Y = A·B | OR: Y = A+B | NOT: Y = Ā | NAND: Y = (A·B)̄ | NOR: Y = (A+B)̄",
        explanation = """
### 5.1 Conductors, Insulators & Semiconductors
• Band Gap View: Conductors (copper, aluminum) have overlapping valence/conduction bands (free electrons); insulators (glass, rubber) have very large band gaps; semiconductors (Silicon Z=14, Germanium Z=32) have narrow energy gaps (~1.1 eV Si, 0.7 eV Ge) whose conductivity rises rapidly with temperature, light, or doping.
• Intrinsic Silicon: Pure tetravalent crystal forming 4 covalent bonds per atom; thermal excitation creates equal electron (e⁻) and hole (h⁺) carriers.
• Extrinsic Semiconductors (Doping ~1 ppm impurity):
  - N-Type (Negative majority carriers): Doped with pentavalent Group 15 Donor atoms (Phosphorus P, Arsenic As, Antimony Sb) contributing free electrons (n ≫ p).
  - P-Type (Positive majority carriers): Doped with trivalent Group 13 Acceptor atoms (Boron B, Gallium Ga, Indium In) creating mobile electron vacancies called holes (p ≫ n).

### 5.2 P-N Junction Diodes & Rectification
• Depletion Layer & Barrier Potential: Electrons diffuse from n→p and holes from p→n near the boundary, creating immobile charged ions and a built-in barrier (~0.7 V for Si, ~0.3 V for Ge).
• Forward Bias (+ terminal to P, − terminal to N): Reduces depletion width, lowers barrier, and allows large conventional current once V > 0.7 V.
• Reverse Bias (+ terminal to N, − terminal to P): Widens depletion barrier and blocks current (except tiny leakage until Zener breakdown).
• Diode Applications:
  - Half-Wave Rectifier (1 diode): Passes only positive half-cycles of AC.
  - Full-Wave Bridge Rectifier (4 diodes + filter capacitor): Converts both AC half-cycles into smooth DC output.
  - Specialty Diodes: LED (emits photons under forward bias), Photodiode/Solar Cell (converts light to current), Zener Diode (precision voltage regulation in controlled reverse breakdown).

### 5.3 Bipolar Junction Transistors (BJTs) & Amplification
• Three Regions (NPN & PNP): Heavily doped Emitter (E), thin lightly doped Base (B), moderately doped wide Collector (C).
• Current Conservation: I_E = I_B + I_C, where I_B is small control current and current gain β = I_C / I_B (typically 50–300).
• Operating Modes: Cutoff (switch OFF, I_B = 0), Active Region (linear amplifier: small base signal ΔI_B produces amplified ΔI_C = β ΔI_B), and Saturation (switch fully ON).
• Integrated Circuits (ICs): Miniaturize millions/billions of transistors, diodes, and resistors onto single silicon wafers (microprocessors, op-amps, memory).

### 5.4 Digital Electronics & Boolean Logic Gates
• Analog vs. Digital: Analog signals vary continuously; digital signals encode discrete binary states **0 (LOW)** and **1 (HIGH)** resistant to noise.
• Core Truth Tables (Inputs A, B → Output Y):
  - **NOT (Inverter):** Y = Ā → (0→1, 1→0).
  - **AND:** Y = A · B → Output is 1 ONLY when A=1 AND B=1 [(0,0)→0, (0,1)→0, (1,0)→0, (1,1)→1].
  - **OR:** Y = A + B → Output is 1 when A=1 OR B=1 [(0,0)→0, (0,1)→1, (1,0)→1, (1,1)→1].
  - **NAND (Universal Gate):** Inverted AND, Y = (A·B)̄ → Output is 0 ONLY when A=1 AND B=1.
  - **NOR (Universal Gate):** Inverted OR, Y = (A+B)̄ → Output is 1 ONLY when both A=0 AND B=0.
  - **XOR (Exclusive OR):** Y = A ⊕ B → Output is 1 when inputs DIFFER [(0,1)→1, (1,0)→1].
        """.trimIndent(),
        example = "BJT Amplifier & Logic Gate Check: (1) An NPN transistor with β = 120 receives base current I_B = 25 μA: collector current I_C = 120 × 25 μA = 3.0 mA and emitter current I_E = 3.025 mA. (2) For inputs A=1, B=0: AND=0, OR=1, NAND=1, NOR=0, XOR=1.",
        keyTakeaways = listOf(
            "Group 15 donors (P, As) create n-type silicon; Group 13 acceptors (B, Ga) create p-type silicon.",
            "Forward bias conducts across a silicon p-n junction above ~0.7 V; reverse bias blocks AC negative cycles for rectification.",
            "In a BJT transistor, small base current controls a β-times larger collector current (I_E = I_B + I_C).",
            "NAND and NOR are universal logic gates capable of constructing any Boolean digital function.",
        ),
        isBookmarked = false,
        isRead = false,
    )

    val allUnitNotes: List<NoteArticle> = listOf(
        unit1PhysicsAndSociety,
        unit2TwoDimensionalMotion,
        unit3FluidMechanics,
        unit4Electromagnetism,
        unit5BasicElectronics,
    )
}
