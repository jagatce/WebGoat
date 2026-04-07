function startFollowing(user) {
    $.ajax({
        type: 'POST',
        url: 'JWT/kid/follow/' + user
    }).then(function (result) {
        $("#toast").text(result); // Use text() to avoid XSS, or sanitize with a proper escaping library
    })
}