document.addEventListener('DOMContentLoaded', function () {
    var iconMap = {
        local_library: 'library-big',
        dashboard: 'layout-dashboard',
        menu_book: 'book-open',
        group: 'users',
        swap_horiz: 'arrow-left-right',
        delete: 'trash-2',
        check_circle: 'circle-check',
        error: 'circle-alert',
        library_books: 'library-big',
        inventory_2: 'archive',
        bookmark: 'bookmark',
        badge: 'contact',
        assignment: 'clipboard-list',
        edit: 'pencil',
        person_add: 'user-plus',
        add: 'plus',
        search: 'search',
        arrow_back: 'arrow-left',
        person: 'user',
        apartment: 'building-2',
        calendar_month: 'calendar-days',
        call: 'phone',
        mail: 'mail',
        location_on: 'map-pin',
        event: 'calendar',
        event_upcoming: 'calendar-clock',
        expand_more: 'chevron-down'
    };

    document.querySelectorAll('.material-symbols-rounded').forEach(function (element) {
        var name = element.textContent.trim();
        var file = iconMap[name];
        if (!file) return;
        element.textContent = '';
        element.classList.add('local-icon');
        element.style.setProperty('--icon-url', "url('/icons/" + file + ".svg')");
        element.setAttribute('aria-hidden', 'true');
    });
});
