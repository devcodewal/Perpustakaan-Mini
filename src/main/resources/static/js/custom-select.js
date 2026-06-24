document.addEventListener('DOMContentLoaded', function () {
    var footer = document.getElementById('site-footer');
    if (footer) {
        document.body.appendChild(footer);
        footer.hidden = false;
    }
    var selects = document.querySelectorAll('select.custom-select');
    function closeAll(except) {
        document.querySelectorAll('.select-control.is-open').forEach(function (control) {
            if (control !== except) {
                control.classList.remove('is-open');
                control.querySelector('.select-trigger').setAttribute('aria-expanded', 'false');
            }
        });
    }
    selects.forEach(function (select, index) {
        var control = document.createElement('div');
        control.className = 'select-control';
        select.parentNode.insertBefore(control, select);
        control.appendChild(select);
        select.classList.add('select-native');
        var trigger = document.createElement('button');
        trigger.type = 'button';
        trigger.className = 'select-trigger';
        trigger.setAttribute('aria-haspopup', 'listbox');
        trigger.setAttribute('aria-expanded', 'false');
        var leadingIcons = { bukuId: 'menu_book', peminjamId: 'person' };
        var leading = document.createElement('span');
        leading.className = 'select-leading material-symbols-rounded';
        leading.textContent = leadingIcons[select.name] || 'list';
        var value = document.createElement('span');
        value.className = 'select-value';
        var current = select.options[select.selectedIndex] || select.options[0];
        value.textContent = current ? current.textContent : 'Pilih data';
        if (!select.value) trigger.classList.add('is-placeholder');
        var arrow = document.createElement('span');
        arrow.className = 'select-arrow material-symbols-rounded';
        arrow.textContent = 'expand_more';
        trigger.appendChild(leading);
        trigger.appendChild(value);
        trigger.appendChild(arrow);
        var options = document.createElement('div');
        options.className = 'select-options';
        options.id = 'select-options-' + index;
        options.setAttribute('role', 'listbox');
        trigger.setAttribute('aria-controls', options.id);
        Array.from(select.options).forEach(function (option) {
            if (!option.value) return;
            var item = document.createElement('button');
            item.type = 'button';
            item.className = 'select-option';
            item.textContent = option.textContent;
            item.disabled = option.disabled;
            item.setAttribute('role', 'option');
            item.setAttribute('aria-selected', option.selected ? 'true' : 'false');
            if (option.selected) item.classList.add('is-selected');
            item.addEventListener('click', function () {
                select.value = option.value;
                value.textContent = option.textContent;
                trigger.classList.remove('is-placeholder', 'is-invalid');
                options.querySelectorAll('.select-option').forEach(function (other) {
                    other.classList.remove('is-selected');
                    other.setAttribute('aria-selected', 'false');
                });
                item.classList.add('is-selected');
                item.setAttribute('aria-selected', 'true');
                select.dispatchEvent(new Event('change', { bubbles: true }));
                control.classList.remove('is-open');
                trigger.setAttribute('aria-expanded', 'false');
                trigger.focus();
            });
            options.appendChild(item);
        });
        control.appendChild(trigger);
        control.appendChild(options);
        trigger.addEventListener('click', function () {
            var opening = !control.classList.contains('is-open');
            closeAll(control);
            control.classList.toggle('is-open', opening);
            trigger.setAttribute('aria-expanded', String(opening));
        });
        select.addEventListener('invalid', function () { trigger.classList.add('is-invalid'); });
    });
    document.addEventListener('click', function (event) {
        if (!event.target.closest('.select-control')) closeAll();
    });
    document.addEventListener('keydown', function (event) {
        if (event.key === 'Escape') closeAll();
    });
});
