# 🎮 GAME PRD — "DUELIST OF PARIS"

---

# 1. Vision

## Core Fantasy
You are a forgotten duelist in a poetic, mystical Paris, rising from obscurity to become a legendary modern gladiator.

## Player Experience Goals
- Feel clear progression (weak → powerful)
- Experience tight, skill-based combat
- Build identity (gear, character, style)
- Enjoy short, satisfying sessions
- Experience emotional tension and clutch victories

---

# 2. Core Pillars

## 2.1 Combat Feel
- Turn-based with real-time defensive skill
- High tension, timing-based gameplay
- Inspired by Clair Obscur Expedition 33

## 2.2 Progression Loop
Train → Fight → Earn → Upgrade → Unlock → Repeat

## 2.3 Aesthetic Identity
- Romanticized “fairy Paris”
- **Combat presentation:** Reference **Final Fantasy Brave Exvius (FFBE)** for **battle framing** — portrait-friendly stage, side / pseudo-depth placement of combatants, clear UI hierarchy for abilities and tempo (not necessarily every FFBE mechanic; use as layout and camera/readability reference).
- **Characters:** **Pixel-art** sprites in combat (readable at mobile sizes). Early MVP screens may use placeholders; sprite pipeline and atlas discipline should converge on this look.
- **Supersedes:** The earlier “minimalist stickman + elegant effects” line for **in-combat** hero/enemy depiction; elegant VFX Layer on top is still desirable.
- Poetic, melancholic tone

## 2.4 Mobile First
- 1–5 minute sessions
- Quick restart
- Touch-first design

---

# 3. Core Gameplay Loop

```text
Train stats
   ↓
Enter fight
   ↓
Win / Lose
   ↓
Earn rewards (gold, fame)
   ↓
Upgrade / Unlock
   ↓
Repeat
```

---

# 4. Core Systems

---

# 4.1 Player Stats

| Stat | Description |
|------|-------------|
| STR | Damage |
| DEF | Damage reduction |
| SPD | Attack speed |
| ACC | Hit chance |
| DODGE | Avoid attacks |

---

# 4.2 Combat System (Turn-Based Hybrid with Skill Defense)

## 4.2.1 Core Concept

Turn-based combat enhanced with real-time defensive actions.

The player and enemy alternate turns, but combat defense requires active player skill during attack sequences.

## 4.2.2 Combat Flow

```text
Player Turn
   ↓
Player selects attack
   ↓
Attack combo sequence plays
   ↓
Enemy reacts

Enemy Turn
   ↓
Enemy launches combo
   ↓
Player reacts in real-time:
- dodge
- parry
- fail

Resolve results
   ↓
Repeat
```

## 4.2.3 Combo Attack System

Each attack consists of multiple hits.

Each hit has:
- Timing
- Speed
- Type
- Damage
- Telegraph animation

Example:

```text
Enemy Combo:
Hit 1 → fast slash
Hit 2 → delayed thrust
Hit 3 → heavy finisher
```

## 4.2.4 Defensive Mechanics

### Dodge
- Easier timing
- Avoids damage
- Safer option
- No counter attack

### Parry
- Tight timing window
- Higher skill requirement
- Cancels damage
- Builds counter opportunity

## 4.2.5 Full Combo Parry

If the player successfully parries ALL attacks in a combo:

- Trigger powerful counter attack
- Bonus visual effects
- Fame increase potential
- Strong emotional reward

This is one of the core satisfaction systems of the game.

## 4.2.6 Partial Defense

If player:
- Parries some hits
- Dodges others

Then:
- Reduced damage
- No full counter attack

## 4.2.7 Failure

If player misses timing:
- Full damage received
- Possible stagger effect

## 4.2.8 Counter Attack System

Triggered by:
- Full combo parry

Effects:
- High damage
- Dramatic animation
- Slow-motion emphasis
- Visual reward feedback

## 4.2.9 Stamina System

- Attacks consume stamina
- Prevents attack spam
- Adds pacing and tactical decisions

## 4.2.10 Difficulty Scaling

Difficulty increases through:
- Longer combos
- Irregular timing
- Fake delays
- Faster attacks
- Mixed combo patterns

## 4.2.11 Combat Goals

Combat should create:
- High tension
- Skill expression
- “One more try” feeling
- Emotional peaks

## 4.2.12 Monetization Synergy

This combat system enables:
- Retry monetization after near-loss
- Rewarded recovery mechanics
- Emotional engagement moments

## 4.2.13 Technical Design

Combat should be:
- Deterministic
- Data-driven
- Modular

Example structure:

```text
AttackSequence
 └── List<Hit>

Hit
 ├── timing
 ├── type
 ├── damage
 └── animation
```

---

# 4.3 Training System

## Training Types
- Strength
- Speed
- Defense
- Accuracy
- Dodge

## Design
- Short actions
- Energy/time cost
- Guaranteed progress

---

# 4.4 Fight System

## Fight Types
- Low-level fights
- Ranked fights
- Boss fights
- Event fights

## Rewards
- Gold
- Fame
- Unlock tokens

---

# 4.5 Progression System

## Player Progression
- Levels
- Fame rank
- Unlock tiers

## Unlocks
- Opponents
- Arenas
- Weapons
- Characters
- Features

---

# 4.6 Armory System

## Equipment Types
- Weapons
- Armor
- Accessories

## Effects
- Stat boosts
- Special modifiers
- Cosmetic identity

---

# 4.7 Character System

Multiple unlockable duelists.

Each character has:
- Stat bias
- Unique animations
- Cosmetic identity
- Fighting style flavor

---

# 5. Game Economy

## Currencies
- Gold
- Premium currency (later)

## Currency Sources
- Fights
- Ads
- Purchases
- Events

## Currency Sinks
- Training
- Equipment
- Upgrades
- Unlocks

---

# 6. Monetization Strategy

## 6.1 Philosophy

Create desire, not frustration.

Players should always feel:
- Free progression is possible
- Spending accelerates progression or expression
- Skill matters more than money

## 6.2 Controlled Friction Systems

### Training Friction
- Energy/time limitation
- Encourages return sessions

### Fight Friction
- Near-loss emotional moments

### Progression Friction
- Gradual unlock pacing

## 6.3 Monetization Features

### Starter Pack
Early conversion offer.

Includes:
- Strong early weapon
- Gold
- Cosmetic bonus
- Minor boost

Must feel valuable early without breaking long-term balance.

### Rewarded Ads
Used for:
- Retry after loss
- Bonus rewards
- Training boosts

### In-App Purchases
- Gold packs
- Equipment packs
- Cosmetics
- Convenience boosts

### Cosmetics
- Weapon trails
- Hit effects
- Character effects
- Arena flair

### Future Systems
- Battle pass
- Limited-time events
- Fame multipliers

---

# 7. Art Direction

## Visual Style
- Minimalist stickman base
- Elegant combat effects
- Paris-inspired fantasy environments
- Soft lighting
- Atmospheric fog and glow

## Mood
- Dream-like
- Poetic
- Slightly melancholic

---

# 8. Animation Style

- Fluid
- Readable
- Strong anticipation
- Heavy impact emphasis
- Smooth transitions

---

# 9. Audio Direction

## Music
- Piano-focused
- Ambient orchestral
- French-inspired tones

## Sound Effects
- Clean impacts
- Metallic touches
- Atmospheric ambience

---

# 10. UX / UI

- Minimal UI
- Fast navigation
- Mobile-friendly controls
- Clear progression visibility

---

# 11. Technical Architecture

## Core Principles
- Data-driven
- Modular
- Deterministic combat
- AI-agent-friendly

## Core Modules

```text
Combat
Progression
Economy
Training
UI
Save
Multiplayer
```

## Data Models

```text
PlayerData
EnemyData
WeaponData
TrainingData
RewardData
PlayerSnapshot
GuildData
```

---

# 12. Multiplayer & Social Systems

## 12.1 Philosophy

Multiplayer is async-first.

Goals:
- Increase retention
- Encourage social attachment
- Avoid real-time networking complexity

## 12.2 Async PvP

Players fight:
- AI-controlled snapshots of real players

Snapshot includes:
- Stats
- Equipment
- Build
- Combat behavior profile

## 12.3 Async Co-op

Players contribute asynchronously to:
- Shared boss fights
- Guild objectives

Rewards scale with contribution.

## 12.4 Guild System

### Features
- Join/create guild
- Guild progression
- Guild rankings

### Guild Activities
- Guild bosses
- Shared events
- Seasonal competition

## 12.5 Friends System

### Features
- Add friends
- Compare progression
- Friendly challenges

Optional:
- Daily gifts

## 12.6 PvP Balance Philosophy

- Avoid pay-to-win
- Skill remains critical
- Optional stat normalization later

## 12.7 Backend Strategy

### MVP
- Lightweight backend
- Snapshot storage
- Basic leaderboard

### Later
- Guild systems
- Events
- Cloud save
- Live services

---

# 13. AI Agent Workflow

## AI Roles

### Game Designer Agent
- Balance systems
- Tune progression

### System Designer Agent
- Architecture
- Data structures

### Developer Agent
- Implement features

### UX Agent
- Improve flow

### Marketing Agent
- Positioning
- Monetization strategy

## Execution Model

Tasks must be:
- Small
- Isolated
- Testable

Example:

```text
TASK: Implement dodge system
- iframe window
- cooldown
- animation trigger
```

---

# 14. Development Phases

## Phase 1 — MVP
- Combat prototype
- Training system
- One enemy
- Basic progression

## Phase 2 — Progression
- Rewards
- Multiple enemies
- Unlocks

## Phase 3 — Content
- Armory
- Characters
- Bosses

## Phase 4 — Multiplayer
- Async PvP
- Leaderboards

## Phase 5 — Monetization
- Ads
- IAP

## Phase 6 — Social
- Guilds
- Async coop

## Phase 7 — Polish
- Animation refinement
- Audio
- UX improvements

---

# 15. Success Metrics

## Early Metrics
- D1 retention
- Session length

## Mid Metrics
- Engagement
- Progression completion

## Late Metrics
- Revenue
- Conversion rate
- Long-term retention

---

# 16. Risks

- Combat lacks satisfaction
- Poor pacing
- Over-aggressive monetization
- Multiplayer complexity

---

# 17. Your Role

You are:
- Game Director
- Tester
- Final decision maker

AI Agents:
- Design
- Build
- Iterate

---

# 18. Final Goal

Create a mobile game that:
- Feels satisfying to play
- Builds emotional engagement
- Has strong progression
- Monetizes sustainably
- Creates long-term player attachment