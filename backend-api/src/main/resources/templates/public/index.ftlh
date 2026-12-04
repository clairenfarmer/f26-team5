<#assign pageTitle="Home - HobbyCircles">
    <#include "/shared/head.ftlh">
        <#include "/shared/nav.ftlh">

    <!-- Main header -->
    <section class="section">
        <div class="container">
            <div class="dashboard-header">
                <div class="dashboard-title">Hobby Circles</div>
                <div class="dashbaord-subtitle">Your one-stop platform for finding and managing hobby groups and events.
                </div>
            </div>
        </div>
    </section>

    <div class="container text-center">
        <button type="button" class="btn btn-dark btn-lg" onclick="window.location.href='/individual-register'">I want to find a group!</button>
        <button type="button" class="btn btn-dark btn-lg" onclick="window.location.href='/group-register'">I want to register my group!</button>
    </div>

    <h3 class="text-center mt-5 display-5">Featured Groups</h3>

    <section class="section">
        <div class="container">
            <div class="grid grid-3">

                <!-- Group Card 1 -->
                <div class="group-card">
                    <div class="group-image">
                        <img class="card-img-top" src="customer-prototype-pages/assetsUser/crochet.jpeg"
                            height="220px" />
                    </div>
                    <div class="group-info">
                        <h3 class="group-name">Crochet Club</h3>
                        <p class="trainer-interest">Crafts</p>
                        <div class="group-bio">Share projects, get advice for all skill levels!</div>
                    </div>
                </div>

                <!-- Group Card 2 -->
                <div class="group-card">
                    <div class="group-image">
                        <img class="card-img-top" src="customer-prototype-pages/assetsUser/games.jpg" height="220px" />
                    </div>
                    <div class="group-info">
                        <h3 class="group-name">Table Top Gaming</h3>
                        <p class="trainer-interest">Games</p>
                        <div class="group-bio">Bring your favorite board/card games to our weekly gatherings! Inquire
                            for DND campaigns.</div>
                    </div>
                </div>

                <!-- Group Card 3 -->
                <div class="group-card">
                    <div class="group-image">
                        <img class="card-img-top" src="customer-prototype-pages/assetsUser/crossStitch.webp"
                            height="220px" />
                    </div>
                    <div class="group-info">
                        <h3 class="group-name">Cross Stitching Club</h3>
                        <p class="trainer-interest">Crafts</p>
                        <div class="group-bio">Share patterns and advice ranging from beginners to experts.</div>
                    </div>
                </div>

                <!-- Group Card 4 -->
                <div class="group-card">
                    <div class="group-image">
                        <img class="card-img-top" src="customer-prototype-pages/assetsUser/climb.jpg" height="220px" />
                    </div>
                    <div class="group-info">
                        <h3 class="group-name">Competitive Climbing Club</h3>
                        <p class="trainer-interest">Sports</p>
                        <div class="group-bio">Hone your climbing with others and attend competitions.</div>
                    </div>
                </div>
    </section>

    <h3 class="text-center mt-5 display-5">What We Do</h3>


    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-8">

            </div>
        </div>

        <!-- Comments and Questions -->
        <div class="card mt-4">
            <div class="card-header">
                <h2 style="font-size: 1.3rem; font-weight: 700;">About Hobby Circles</h2>
            </div>
            <div class="card-content">
                <p style="color: #666; line-height: 1.5;">
                    Hobby Circles is an event promotion platform designed to connect individuals to hobby groups of
                    similar interests. The system supports customers seeking one-time events, or regularly scheduled
                    club meetings. Hobby Circles streamlines the process of discovering groups and events, RSVPing,
                    tracking past events, and leaving questions and comments all within a clean, user-centered
                    interface.
                </p>
            </div>
        </div>
    </div>
</body>

</html>