document.addEventListener('DOMContentLoaded', function () {
    var icons = {
        judul: 'menu_book',
        penulis: 'person',
        penerbit: 'apartment',
        tahunTerbit: 'calendar_month',
        stok: 'inventory_2',
        nama: 'badge',
        email: 'mail',
        noTelepon: 'call',
        alamat: 'location_on',
        tanggalPinjam: 'event',
        tanggalJatuhTempo: 'event_upcoming'
    };

    document.querySelectorAll('.form-card input:not([type="hidden"]), .form-card textarea').forEach(function (field) {
        if (field.closest('.input-with-icon')) return;
        var iconName = icons[field.name];
        if (!iconName) return;
        var wrapper = document.createElement('div');
        wrapper.className = 'input-with-icon' + (field.tagName === 'TEXTAREA' ? ' is-textarea' : '');
        field.parentNode.insertBefore(wrapper, field);
        wrapper.appendChild(field);
        var icon = document.createElement('span');
        icon.className = 'field-icon material-symbols-rounded';
        icon.textContent = iconName;
        wrapper.insertBefore(icon, field);
    });
});
