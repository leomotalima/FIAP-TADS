import { ParamList } from "@/types/paramList";
import { NativeStackScreenProps } from "@react-navigation/native-stack";
import { useEffect, useState } from "react";
import { FlatList, Pressable, StyleSheet, Text, View } from "react-native";

export default function Home(props: NativeStackScreenProps<ParamList>) {
    const [alunos, setAlunos] = useState<Aluno[]>([
    ]);
    const fetchAlunos = async () => {
        const response = await fetch("https://6414e8c38dade07073cb2a6a.mockapi.io/api/v1/users");
        const data: Aluno[] = await response.json();
        setAlunos(data);
    }
    useEffect(() => {
        fetchAlunos();
    }, [])

    const { navigation } = props
    const renderItem = ({ item }: { item: Aluno }) => {
        return (
            <Pressable onPress={() => {
                navigation.navigate("Details", { id: item.id })
            }}>
                <View style={style.alunoContainer}>
                    <Text>{item.firstName}</Text>
                    <Text>{item.lastName}</Text>
                </View>
            </Pressable>

        )
    }
    return (
        <View>
            <FlatList
                data={alunos}
                renderItem={renderItem}
                keyExtractor={(item: Aluno) => item.id.toString()}
            >
            </FlatList>
        </View>
    )
}
const style = StyleSheet.create({
    alunoContainer: {
        flex: 1,
        flexDirection: 'row',
        justifyContent: 'flex-start',
        gap: 10,
        alignItems: 'center',
        padding: 10,
        backgroundColor: '#fff',
    }
});