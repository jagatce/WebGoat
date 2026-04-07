function follow(user) {
    $.ajax({
        type: 'POST',
        url: 'JWT/kid/follow/' + user
    }).then(function (result) {
        $("#toast").text(result); // or use a sanitizer library before inserting
    })
}