From eclipse-temurin:21-jre-jammy
USER root
ARG WARNAME
ENV WARNAME=$WARNAME
RUN useradd -ms /bin/bash bancsuser
USER bancsuser
WORKDIR /home/bancsuser
ADD --chown=bancsuser $WARNAME /home/bancsuser
COPY --chown=bancsuser ./bin/src/main/resources /home/bancsuser/resources
EXPOSE 8080
CMD java -jar $WARNAME -Dloader.path=/home/bancsuser/resources
