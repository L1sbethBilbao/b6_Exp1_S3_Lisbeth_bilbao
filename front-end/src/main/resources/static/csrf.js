/** Lee la cookie XSRF-TOKEN que Spring Security emite con CookieCsrfTokenRepository. */
function csrfHeaders(extra) {
    const h = Object.assign({}, extra || {});
    const m = document.cookie.match(/(?:^|; )XSRF-TOKEN=([^;]+)/);
    if (m) {
        h['X-XSRF-TOKEN'] = decodeURIComponent(m[1]);
    }
    return h;
}
