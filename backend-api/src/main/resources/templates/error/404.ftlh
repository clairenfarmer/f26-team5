<#assign pageTitle="Page Not Found - HobbyCircles">
<#include "/shared/head.ftlh">
<#include "/shared/nav.ftlh">

<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-9 mt-5">
            <div class="card shadow-sm p-4 text-center">
                <div class="display-4 fw-bold mb-2">404</div>
                <h3 class="mb-3">Page Not Found</h3>

                <#if message?? && message?has_content>
                    <p class="mb-2">${message}</p>
                <#else>
                    <p class="mb-2">Sorry, we couldn't find the page you were looking for.</p>
                </#if>

                <#if path?? && path?has_content>
                    <p class="text-muted small mb-4">Requested: <code>${path}</code></p>
                </#if>

                <div class="d-grid gap-3 d-md-flex justify-content-md-center">
                    <#if userRole?? && userRole == "group">
                        <a href="/hobbygroups/dashboard" class="btn btn-warning btn-lg">Back to Dashboard</a>
                    <#elseif userRole?? && userRole == "individual">
                        <a href="/individuals/dashboard" class="btn btn-warning btn-lg">Back to Dashboard</a>
                    <#else>
                        <a href="/login" class="btn btn-warning btn-lg">Log In</a>
                        <a href="/register" class="btn btn-outline-dark btn-lg">Register</a>
                    </#if>
                </div>
            </div>
        </div>
    </div>
</div>

</body>

</html>