function submit_secret_credentials() {
    var xhttp = new XMLHttpRequest();
    xhttp['open']('POST', 'InsecureLogin/login', true);
	//sending the request is obfuscated, to descourage js reading
	// Prompt user for credentials via a login form, then pass as variables: xhttp.send(JSON.stringify({username: userInput, password: userPassword}));
}