/**
 * sidebar.js — TreeView Sidebar + Menú Dinámico por Perfil
 * Gestor de Proyectos Monster
 *
 * USO: Llamar a initSidebar('nombre-pagina.html') al final del body.
 * El sidebar filtra automáticamente los items según las opciones
 * asignadas al perfil del usuario en sesión.
 */

// ── Estructura completa del TreeView ────────────────────────────────────
const TREE_CONFIG = [
    {
        id: 'personal', icon: '🏢', label: 'Personal',
        groups: [
            {
                id: 'personal-basicas', label: 'Gestión Tablas Básicas',
                items: [
                    { icon: '🏭', label: 'Departamentos', href: 'departamentos.html', opcion: 'OP01' },
                    { icon: '📋', label: 'Cargos',        href: 'cargos.html',        opcion: 'OP02' },
                    { icon: '👥', label: 'Empleados',     href: 'empleados.html',     opcion: 'OP03' },
                ]
            },
            {
                id: 'personal-reportes', label: 'Reportes',
                items: [
                    { icon: '📄', label: 'Reporte Lista', href: 'reporte-lista.html', opcion: 'OP06' },
                    { icon: '🪪', label: 'Reporte Ficha', href: 'reporte-ficha.html', opcion: 'OP07' },
                ]
            }
        ]
    },
    {
        id: 'finanzas', icon: '💰', label: 'Finanzas',
        groups: [
            {
                id: 'finanzas-basicas', label: 'Gestión Tablas Básicas',
                items: [
                    { icon: '🏦', label: 'Bancos',            href: 'bancos.html',            opcion: 'OP08' },
                    { icon: '💳', label: 'Cuentas Bancarias', href: 'cuentas-bancarias.html', opcion: 'OP09' },
                ]
            },
            {
                id: 'finanzas-procesos', label: 'Procesos',
                items: [
                    { icon: '⚙', label: 'Procesos', href: 'proc-finanzas.html', opcion: 'OP10' },
                ]
            },
            {
                id: 'finanzas-reportes', label: 'Reportes',
                items: [
                    { icon: '📊', label: 'Reportes', href: 'rep-finanzas.html', opcion: 'OP11' },
                ]
            }
        ]
    },
    {
        id: 'proyectos', icon: '📁', label: 'Gestión Proyectos',
        groups: [
            {
                id: 'proyectos-basicas', label: 'Gestión Tablas Básicas',
                items: [
                    { icon: '📂', label: 'Proyectos', href: 'proyectos.html', opcion: 'OP12' },
                ]
            },
            {
                id: 'proyectos-procesos', label: 'Procesos',
                items: [
                    { icon: '⚙', label: 'Procesos', href: 'proc-proyectos.html', opcion: 'OP13' },
                ]
            },
            {
                id: 'proyectos-reportes', label: 'Reportes',
                items: [
                    { icon: '📊', label: 'Reportes', href: 'rep-proyectos.html', opcion: 'OP14' },
                ]
            }
        ]
    },
    {
        id: 'seguridades', icon: '🔐', label: 'Seguridades',
        groups: [
            {
                id: 'seguridades-basicas', label: 'Gestión Tablas Básicas',
                items: [
                    { icon: '👤', label: 'Usuarios',       href: 'usuarios.html',       opcion: 'OP15' },
                    { icon: '🔑', label: 'Perfiles',       href: 'perfiles.html',       opcion: 'OP04' },
                    { icon: '👥', label: 'Asig. Perfiles', href: 'asignar-perfil.html', opcion: 'OP04' },
                    { icon: '⚙',  label: 'Opciones',       href: 'opcion-perfil.html',  opcion: 'OP05' },
                    { icon: '🖥',  label: 'Sistemas',       href: 'sistemas.html',       opcion: 'OP16' },
                ]
            },
            {
                id: 'seguridades-reportes', label: 'Reportes',
                items: [
                    { icon: '📊', label: 'Reportes', href: 'rep-seguridades.html', opcion: 'OP17' },
                ]
            }
        ]
    }
];

// ── Cargar opciones del perfil del usuario en sesión ─────────────────────
async function cargarOpcionesPerfil() {
    try {
        const sesion = JSON.parse(sessionStorage.getItem('usuario') || '{}');
        if (!sesion.codigo) return null; // Sin sesión → mostrar todo

        const res = await fetch(`http://localhost:8080/api/auth/mis-opciones?usuarioCodigo=${sesion.codigo}`);
        if (!res.ok) return null;

        const opciones = await res.json();
        return new Set(opciones.map(o => o.codigo)); // Set de códigos: {'OP01','OP02',...}
    } catch(e) {
        return null; // Si falla, mostrar todo
    }
}

// ── Renderizar el sidebar ─────────────────────────────────────────────────
function renderSidebar(activePage, opcionesPermitidas) {
    const container = document.getElementById('sidebarTree');
    if (!container) return;

    let html = '';

    TREE_CONFIG.forEach((mod, mi) => {
        // Filtrar items del módulo según permisos
        const groupsVisibles = mod.groups.map(grp => ({
            ...grp,
            items: grp.items.filter(item =>
                // Mostrar si no hay filtro (null) o si tiene permiso
                opcionesPermitidas === null || opcionesPermitidas.has(item.opcion)
            )
        })).filter(grp => grp.items.length > 0);

        // Si el módulo no tiene grupos visibles, no mostrarlo
        if (groupsVisibles.length === 0) return;

        const modHasActive = groupsVisibles.some(g =>
            g.items.some(item => item.href === activePage));

        html += `
        <div class="tree-module">
            <button class="tree-module-btn ${modHasActive ? 'open' : ''}"
                    onclick="toggleModule('mod-${mod.id}', this)">
                <span class="tree-module-icon">${mod.icon}</span>
                <span class="tree-module-label">${mod.label}</span>
                <span class="tree-chevron">▶</span>
            </button>
            <div class="tree-group ${modHasActive ? 'open' : ''}" id="mod-${mod.id}">`;

        groupsVisibles.forEach((grp, gi) => {
            const grpHasActive = grp.items.some(item => item.href === activePage);

            html += `
                <button class="tree-group-btn ${grpHasActive ? 'open' : ''}"
                        onclick="toggleGroup('grp-${mod.id}-${gi}', this)">
                    <span>📁 ${grp.label}</span>
                    <span class="tree-group-chevron">▶</span>
                </button>
                <div class="tree-items ${grpHasActive ? 'open' : ''}" id="grp-${mod.id}-${gi}">`;

            grp.items.forEach(item => {
                const isActive = item.href === activePage;
                const cls = ['tree-item', isActive ? 'active' : ''].filter(Boolean).join(' ');

                html += `
                    <a href="${item.href}" class="${cls}">
                        <span class="tree-item-icon">${item.icon}</span>
                        <span class="tree-item-label">${item.label}</span>
                    </a>`;
            });

            html += `</div>`; // tree-items
        });

        html += `</div></div>`; // tree-group + tree-module

        if (mi < TREE_CONFIG.length - 1) {
            html += `<div class="tree-divider"></div>`;
        }
    });

    container.innerHTML = html || `
        <div style="padding:20px;text-align:center;color:rgba(255,255,255,.3);font-size:13px">
            Sin opciones asignadas.<br>Contacta al administrador.
        </div>`;
}

// ── Toggle módulo (nivel 1) ───────────────────────────────────────────────
function toggleModule(groupId, btn) {
    const group = document.getElementById(groupId);
    if (!group) return;
    const isOpen = group.classList.contains('open');
    group.classList.toggle('open', !isOpen);
    btn.classList.toggle('open', !isOpen);
}

// ── Toggle grupo (nivel 2) ────────────────────────────────────────────────
function toggleGroup(itemsId, btn) {
    const items = document.getElementById(itemsId);
    if (!items) return;
    const isOpen = items.classList.contains('open');
    items.classList.toggle('open', !isOpen);
    btn.classList.toggle('open', !isOpen);
}

// ── Inicializar sidebar ───────────────────────────────────────────────────
async function initSidebar(activePage) {
    // Cargar opciones del perfil del usuario
    const opcionesPermitidas = await cargarOpcionesPerfil();
    // Renderizar con filtro
    renderSidebar(activePage, opcionesPermitidas);
}