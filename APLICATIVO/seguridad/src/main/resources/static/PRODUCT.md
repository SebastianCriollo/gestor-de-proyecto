# Product

## Register

product

## Users

University students and instructors in the NRC30717 web programming course. Users interact with the system as simulated HR/admin staff: the primary task on any screen is managing entities (departments, roles, employees, profiles) through CRUD operations. Instructors evaluate the system as a full-stack demonstration project.

## Product Purpose

Gestor Monster is an internal HR and project management CRUD system for the fictional company "Monstruos S.A." (Monsters Inc.-themed). It exists to demonstrate full-stack Java + HTML/CSS/JS skills: user authentication, department/role/employee management, profile assignment, and printed reports — all running against a Spring Boot API at localhost:8080. Success means the system works correctly end-to-end and looks polished enough to impress evaluators.

## Brand Personality

Playful · Bold · Professional. The Monsters Inc. theme is intentional and should be kept — the monster eyes, fur-spot animations, and emoji-driven iconography are part of the character. But the UI must also feel solid and trustworthy for a simulated internal tool: clear hierarchy, readable type, reliable feedback on every action.

## Anti-references

- Generic Bootstrap CRUD admin panels (navy + white, default tables with no personality)
- Over-designed dark dashboards that sacrifice readability for atmosphere
- Pastel "fun" themes that feel too toy-like for an admin tool
- SaaS landing-page patterns (hero metrics, gradient text, identical icon-card grids)

## Design Principles

1. **Character with purpose.** The monster theme is a feature, not decoration — every themed element should earn its place by also improving the UX (the blinking eyes signal the brand, the dark bg reduces eye strain, the green accent guides primary actions).
2. **Clarity over cleverness.** Labels, table headers, and action buttons must be immediately legible. No puzzle UX.
3. **Feedback on every action.** Every save, delete, or error must produce a visible response (toast, alert, modal) so users always know what happened.
4. **Consistent rhythm.** All pages share the same sidebar, topbar, and component vocabulary. No one-off styles.
5. **Graceful at any data volume.** Empty states, loading states, and overflow on long text values must all be designed — not afterthoughts.

## Accessibility & Inclusion

WCAG AA as a target minimum. Body text must hit ≥4.5:1 contrast on the dark backgrounds. Reduced-motion alternative required for the fur-spot and card entrance animations. Spanish language throughout; no untranslated strings.
