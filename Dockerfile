From eclipse-temurin:21-jre-jammy
USER root
ARG WARNAME
ENV WARNAME=$WARNAME
RUN useradd -ms /bin/bash bancsuser
USER bancsuser
WORKDIR /home/bancsuser
ADD --chown=bancsuser $WARNAME /home/bancsuser
EXPOSE 8080
CMD java -jar $WARNAME
